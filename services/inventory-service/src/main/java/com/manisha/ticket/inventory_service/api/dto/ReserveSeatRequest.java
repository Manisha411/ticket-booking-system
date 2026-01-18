package com.manisha.ticket.inventory_service.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ReserveSeatRequest {
    @NotNull
    public Long showId;

    @NotBlank
    public String userId;

    @Min(1)
    public int seatCount;

    @NotBlank
    public String reservationId; // idempotency key
}
