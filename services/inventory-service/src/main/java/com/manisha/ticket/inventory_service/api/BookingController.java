package com.manisha.ticket.inventory_service.api;

import com.manisha.ticket.inventory_service.api.dto.ConfirmBookingRequest;
import com.manisha.ticket.inventory_service.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final InventoryService inventoryService;

    public BookingController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/confirm")
    public ResponseEntity<Void> confirmBooking(@Valid @RequestBody ConfirmBookingRequest request) {
        inventoryService.confirmBooking(request);
        return ResponseEntity.ok().build();
    }
}
