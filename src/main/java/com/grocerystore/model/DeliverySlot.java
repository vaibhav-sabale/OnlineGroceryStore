package com.grocerystore.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(
    name = "delivery_slots",
    uniqueConstraints = @UniqueConstraint(columnNames = {"deliveryDate", "startTime", "endTime"})
)
public class DeliverySlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private LocalDate deliveryDate;

    @NotNull
    @Column(nullable = false)
    private LocalTime startTime;

    @NotNull
    @Column(nullable = false)
    private LocalTime endTime;

    @NotNull
    @Column(nullable = false)
    private Integer maxCapacity = 10;

    @Column(nullable = false)
    private Integer currentBookings = 0;

    @Column(nullable = false)
    private Boolean active = true;

    // Constructors
    public DeliverySlot() {}

    public DeliverySlot(LocalDate deliveryDate, LocalTime startTime, LocalTime endTime, Integer maxCapacity) {
        this.deliveryDate = deliveryDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxCapacity = maxCapacity;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public Integer getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; }

    public Integer getCurrentBookings() { return currentBookings; }
    public void setCurrentBookings(Integer currentBookings) { this.currentBookings = currentBookings; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    // Utility methods
    public boolean isAvailable() {
        return active && currentBookings < maxCapacity;
    }

    public int getAvailableSlots() {
        return maxCapacity - currentBookings;
    }

    public String getTimeRange() {
        return startTime + " - " + endTime;
    }

    public String getFormattedTimeRange() {
        return formatTime(startTime) + " - " + formatTime(endTime);
    }

    private String formatTime(LocalTime time) {
        int hour = time.getHour();
        int minute = time.getMinute();
        String amPm = hour >= 12 ? "PM" : "AM";

        if (hour == 0) {
            hour = 12;
        } else if (hour > 12) {
            hour = hour - 12;
        }

        return String.format("%d:%02d %s", hour, minute, amPm);
    }
}