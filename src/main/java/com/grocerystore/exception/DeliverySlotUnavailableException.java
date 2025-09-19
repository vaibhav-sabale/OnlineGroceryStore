package com.grocerystore.exception;

public class DeliverySlotUnavailableException extends RuntimeException {

    public DeliverySlotUnavailableException(String message) {
        super(message);
    }

    public DeliverySlotUnavailableException(Long slotId) {
        super("Delivery slot with ID " + slotId + " is not available");
    }
}