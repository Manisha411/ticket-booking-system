package com.manisha.ticket.booking_service.api.dto;

import jakarta.validation.constraints.NotBlank;

public class ConfirmBookingRequest {
    @NotBlank
    public String bookingId;
}
