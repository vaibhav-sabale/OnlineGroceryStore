package com.grocerystore.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.grocerystore.model.DeliverySlot;

public interface DeliverySlotDAO extends JpaRepository<DeliverySlot, Long> {

    List<DeliverySlot> findByDeliveryDateAndActiveTrue(LocalDate deliveryDate);

    @Query("SELECT ds FROM DeliverySlot ds WHERE ds.deliveryDate BETWEEN :startDate AND :endDate AND ds.active = true ORDER BY ds.deliveryDate, ds.startTime")
    List<DeliverySlot> findAvailableSlotsBetweenDates(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT ds FROM DeliverySlot ds WHERE ds.deliveryDate >= :date AND ds.active = true AND ds.currentBookings < ds.maxCapacity ORDER BY ds.deliveryDate, ds.startTime")
    List<DeliverySlot> findAvailableSlotsFromDate(@Param("date") LocalDate date);

    List<DeliverySlot> findByDeliveryDateAndStartTimeAndEndTime(LocalDate deliveryDate, java.time.LocalTime startTime, java.time.LocalTime endTime);
}