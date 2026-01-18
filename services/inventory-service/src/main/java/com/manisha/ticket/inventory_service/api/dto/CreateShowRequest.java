package com.manisha.ticket.inventory_service.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CreateShowRequest {
    @NotBlank
    public String showName;

    @Min(1)
    public int totalSeats;
}
