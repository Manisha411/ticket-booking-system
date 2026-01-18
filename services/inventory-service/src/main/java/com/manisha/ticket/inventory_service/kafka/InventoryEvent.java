package com.manisha.ticket.inventory_service.kafka;

import java.time.Instant;

public class InventoryEvent {
    public String type; // SEAT_RESERVED / SEAT_RELEASED / BOOKING_CONFIRMED
    public Long showId;
    public Long seatId;
    public String userId;
    public String reservationId;
    public String bookingId;
    public Instant timestamp;

    public static InventoryEvent now(String type) {
        InventoryEvent e = new InventoryEvent();
        e.type = type;
        e.timestamp = Instant.now();
        return e;
    }
}
