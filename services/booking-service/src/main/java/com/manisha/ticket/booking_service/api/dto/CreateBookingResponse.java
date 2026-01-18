package com.manisha.ticket.booking_service.api.dto;

import java.util.List;

public class CreateBookingResponse {
    public String bookingId;      // ✅ must be String
    public String status;
    public List<Long> seatIds;
    public Integer seatCount;
}
