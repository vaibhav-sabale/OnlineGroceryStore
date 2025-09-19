package com.grocerystore.service.impl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grocerystore.dao.DeliverySlotDAO;
import com.grocerystore.model.DeliverySlot;
import com.grocerystore.service.DeliverySlotService;

@Service
@Transactional
public class DeliverySlotServiceImpl implements DeliverySlotService {

    private static final Logger logger = LoggerFactory.getLogger(DeliverySlotServiceImpl.class);
    private final DeliverySlotDAO deliverySlotDAO;

    public DeliverySlotServiceImpl(DeliverySlotDAO deliverySlotDAO) {
        this.deliverySlotDAO = deliverySlotDAO;
    }

    @Override
    public List<DeliverySlot> getAvailableSlots() {
        return deliverySlotDAO.findAvailableSlotsFromDate(LocalDate.now());
    }

    @Override
    public List<DeliverySlot> getAvailableSlotsForNext7Days() {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(7);
        return deliverySlotDAO.findAvailableSlotsBetweenDates(startDate, endDate);
    }

    @Override
    public Optional<DeliverySlot> findById(Long id) {
        return deliverySlotDAO.findById(id);
    }

    @Override
    public boolean bookSlot(Long slotId) {
        Optional<DeliverySlot> slotOpt = deliverySlotDAO.findById(slotId);
        if (slotOpt.isPresent()) {
            DeliverySlot slot = slotOpt.get();
            if (slot.isAvailable()) {
                slot.setCurrentBookings(slot.getCurrentBookings() + 1);
                deliverySlotDAO.save(slot);
                return true;
            }
        }
        return false;
    }

    @Override
    public void releaseSlot(Long slotId) {
        Optional<DeliverySlot> slotOpt = deliverySlotDAO.findById(slotId);
        if (slotOpt.isPresent()) {
            DeliverySlot slot = slotOpt.get();
            if (slot.getCurrentBookings() > 0) {
                slot.setCurrentBookings(slot.getCurrentBookings() - 1);
                deliverySlotDAO.save(slot);
            }
        }
    }

    @Override
    public DeliverySlot createSlot(LocalDate date, String startTime, String endTime, Integer capacity) {
        LocalTime start = LocalTime.parse(startTime);
        LocalTime end = LocalTime.parse(endTime);

        // Check if slot already exists first
        if (existsForDateAndTime(date, start, end)) {
            logger.debug("Delivery slot already exists for {} {} - {}", date, startTime, endTime);
            // Return the first existing slot (in case of duplicates)
            List<DeliverySlot> existingSlots = deliverySlotDAO.findByDeliveryDateAndActiveTrue(date);
            return existingSlots.stream()
                .filter(slot -> slot.getStartTime().equals(start) && slot.getEndTime().equals(end))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Slot should exist but not found"));
        }

        // Create new slot
        DeliverySlot slot = new DeliverySlot();
        slot.setDeliveryDate(date);
        slot.setStartTime(start);
        slot.setEndTime(end);
        slot.setMaxCapacity(capacity);
        slot.setCurrentBookings(0);
        slot.setActive(true);
        return deliverySlotDAO.save(slot);
    }

    @Override
    public DeliverySlot createSlotSafely(LocalDate date, String startTime, String endTime, Integer capacity) {
        try {
            return createSlot(date, startTime, endTime, capacity);
        } catch (DataIntegrityViolationException e) {
            logger.warn("Constraint violation when creating slot for {} {} - {}: {}", 
                date, startTime, endTime, e.getMessage());
            // Try to find and return existing slot
            LocalTime start = LocalTime.parse(startTime);
            LocalTime end = LocalTime.parse(endTime);
            List<DeliverySlot> existingSlots = deliverySlotDAO.findByDeliveryDateAndActiveTrue(date);
            return existingSlots.stream()
                .filter(slot -> slot.getStartTime().equals(start) && slot.getEndTime().equals(end))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Failed to create or find existing slot"));
        }
    }

    @Override
    public List<DeliverySlot> getSlotsForDate(LocalDate date) {
        return deliverySlotDAO.findByDeliveryDateAndActiveTrue(date);
    }

    @Override
    public boolean existsForDateAndTime(LocalDate date, LocalTime startTime, LocalTime endTime) {
        List<DeliverySlot> slots = deliverySlotDAO.findByDeliveryDateAndActiveTrue(date);
        return slots.stream()
            .anyMatch(slot -> slot.getStartTime().equals(startTime) && slot.getEndTime().equals(endTime));
    }

    @Override
    @Transactional
    public int cleanupDuplicateSlots() {
        logger.info("Starting cleanup of duplicate delivery slots...");
        
        // Get all delivery slots
        List<DeliverySlot> allSlots = deliverySlotDAO.findAll();
        
        // Group by unique key and find duplicates
        var duplicateGroups = allSlots.stream()
            .collect(java.util.stream.Collectors.groupingBy(
                slot -> slot.getDeliveryDate() + "_" + slot.getStartTime() + "_" + slot.getEndTime()
            ))
            .entrySet().stream()
            .filter(entry -> entry.getValue().size() > 1)
            .collect(java.util.stream.Collectors.toMap(
                java.util.Map.Entry::getKey,
                java.util.Map.Entry::getValue
            ));

        int deletedCount = 0;
        
        for (var entry : duplicateGroups.entrySet()) {
            List<DeliverySlot> duplicates = entry.getValue();
            logger.warn("Found {} duplicate slots for key: {}", duplicates.size(), entry.getKey());
            
            // Sort by ID and keep the first one (lowest ID)
            duplicates.sort((a, b) -> Long.compare(a.getId(), b.getId()));
            DeliverySlot toKeep = duplicates.get(0);
            
            // Delete the rest
            for (int i = 1; i < duplicates.size(); i++) {
                DeliverySlot toDelete = duplicates.get(i);
                logger.info("Deleting duplicate slot ID: {} for {} {} - {}", 
                    toDelete.getId(), toDelete.getDeliveryDate(), 
                    toDelete.getStartTime(), toDelete.getEndTime());
                deliverySlotDAO.delete(toDelete);
                deletedCount++;
            }
            
            logger.info("Kept slot ID: {} for {} {} - {}", 
                toKeep.getId(), toKeep.getDeliveryDate(), 
                toKeep.getStartTime(), toKeep.getEndTime());
        }
        
        logger.info("Cleanup completed. Deleted {} duplicate delivery slots", deletedCount);
        return deletedCount;
    }

    @Override
    public boolean slotsExistForDateRange(LocalDate startDate, LocalDate endDate) {
        List<DeliverySlot> slots = deliverySlotDAO.findAvailableSlotsBetweenDates(startDate, endDate);
        return !slots.isEmpty();
    }
}