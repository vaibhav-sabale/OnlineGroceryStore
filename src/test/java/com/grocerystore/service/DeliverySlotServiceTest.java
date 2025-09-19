package com.grocerystore.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import com.grocerystore.dao.DeliverySlotDAO;
import com.grocerystore.model.DeliverySlot;
import com.grocerystore.service.impl.DeliverySlotServiceImpl;

@ExtendWith(MockitoExtension.class)
class DeliverySlotServiceTest {

    @Mock
    private DeliverySlotDAO deliverySlotDAO;

    @InjectMocks
    private DeliverySlotServiceImpl deliverySlotService;

    private LocalDate testDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private DeliverySlot testSlot;

    @BeforeEach
    void setUp() {
        testDate = LocalDate.now().plusDays(1);
        startTime = LocalTime.of(9, 0);
        endTime = LocalTime.of(12, 0);
        
        testSlot = new DeliverySlot();
        testSlot.setId(1L);
        testSlot.setDeliveryDate(testDate);
        testSlot.setStartTime(startTime);
        testSlot.setEndTime(endTime);
        testSlot.setMaxCapacity(5);
        testSlot.setCurrentBookings(0);
        testSlot.setActive(true);
    }

    @Test
    void testCreateSlotSafely_Success() {
        // Given
        when(deliverySlotDAO.findByDeliveryDateAndActiveTrue(testDate))
            .thenReturn(Collections.emptyList());
        when(deliverySlotDAO.save(any(DeliverySlot.class))).thenReturn(testSlot);

        // When
        DeliverySlot result = deliverySlotService.createSlotSafely(testDate, "09:00", "12:00", 5);

        // Then
        assertNotNull(result);
        assertEquals(testDate, result.getDeliveryDate());
        assertEquals(startTime, result.getStartTime());
        assertEquals(endTime, result.getEndTime());
        verify(deliverySlotDAO).save(any(DeliverySlot.class));
    }

    @Test
    void testCreateSlotSafely_WithConstraintViolation() {
        // Given
        when(deliverySlotDAO.findByDeliveryDateAndActiveTrue(testDate))
            .thenReturn(Collections.emptyList())
            .thenReturn(Arrays.asList(testSlot));
        when(deliverySlotDAO.save(any(DeliverySlot.class)))
            .thenThrow(new DataIntegrityViolationException("Duplicate key"));

        // When
        DeliverySlot result = deliverySlotService.createSlotSafely(testDate, "09:00", "12:00", 5);

        // Then
        assertNotNull(result);
        assertEquals(testSlot.getId(), result.getId());
    }

    @Test
    void testExistsForDateAndTime_True() {
        // Given
        when(deliverySlotDAO.findByDeliveryDateAndActiveTrue(testDate))
            .thenReturn(Arrays.asList(testSlot));

        // When
        boolean exists = deliverySlotService.existsForDateAndTime(testDate, startTime, endTime);

        // Then
        assertTrue(exists);
    }

    @Test
    void testExistsForDateAndTime_False() {
        // Given
        when(deliverySlotDAO.findByDeliveryDateAndActiveTrue(testDate))
            .thenReturn(Collections.emptyList());

        // When
        boolean exists = deliverySlotService.existsForDateAndTime(testDate, startTime, endTime);

        // Then
        assertFalse(exists);
    }

    @Test
    void testCleanupDuplicateSlots() {
        // Given
        DeliverySlot duplicate1 = new DeliverySlot();
        duplicate1.setId(1L);
        duplicate1.setDeliveryDate(testDate);
        duplicate1.setStartTime(startTime);
        duplicate1.setEndTime(endTime);

        DeliverySlot duplicate2 = new DeliverySlot();
        duplicate2.setId(2L);
        duplicate2.setDeliveryDate(testDate);
        duplicate2.setStartTime(startTime);
        duplicate2.setEndTime(endTime);

        when(deliverySlotDAO.findAll()).thenReturn(Arrays.asList(duplicate1, duplicate2));

        // When
        int deletedCount = deliverySlotService.cleanupDuplicateSlots();

        // Then
        assertEquals(1, deletedCount);
        verify(deliverySlotDAO).delete(duplicate2); // Higher ID should be deleted
        verify(deliverySlotDAO, never()).delete(duplicate1); // Lower ID should be kept
    }

    @Test
    void testSlotsExistForDateRange_True() {
        // Given
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(7);
        when(deliverySlotDAO.findAvailableSlotsBetweenDates(startDate, endDate))
            .thenReturn(Arrays.asList(testSlot));

        // When
        boolean exists = deliverySlotService.slotsExistForDateRange(startDate, endDate);

        // Then
        assertTrue(exists);
    }

    @Test
    void testSlotsExistForDateRange_False() {
        // Given
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(7);
        when(deliverySlotDAO.findAvailableSlotsBetweenDates(startDate, endDate))
            .thenReturn(Collections.emptyList());

        // When
        boolean exists = deliverySlotService.slotsExistForDateRange(startDate, endDate);

        // Then
        assertFalse(exists);
    }
}