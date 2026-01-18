package com.manisha.ticket.booking_service.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CreateBookingRequest {

    @NotNull
    public Long showId;

    @NotBlank
    public String userId;

    // OPTIONAL now
    public List<Long> seatIds;

    @NotNull
    @Min(1)
    public Integer seatCount;
}
