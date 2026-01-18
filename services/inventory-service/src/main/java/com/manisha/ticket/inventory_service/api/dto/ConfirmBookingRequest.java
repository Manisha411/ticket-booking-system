package com.manisha.ticket.inventory_service.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class ConfirmBookingRequest {
    @NotBlank
    public String bookingId;

    @NotNull
    public List<Long> seatIds;
}
