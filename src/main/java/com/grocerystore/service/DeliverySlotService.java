package com.grocerystore.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import com.grocerystore.model.DeliverySlot;

public interface DeliverySlotService {
    List<DeliverySlot> getAvailableSlots();
    List<DeliverySlot> getAvailableSlotsForNext7Days();
    Optional<DeliverySlot> findById(Long id);
    boolean bookSlot(Long slotId);
    void releaseSlot(Long slotId);
    DeliverySlot createSlot(LocalDate date, String startTime, String endTime, Integer capacity);
    DeliverySlot createSlotSafely(LocalDate date, String startTime, String endTime, Integer capacity);
    List<DeliverySlot> getSlotsForDate(LocalDate date);
    boolean existsForDateAndTime(LocalDate date, LocalTime startTime, LocalTime endTime);
    int cleanupDuplicateSlots();
    boolean slotsExistForDateRange(LocalDate startDate, LocalDate endDate);
}