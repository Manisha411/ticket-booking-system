package com.manisha.ticket.inventory_service.api;

import com.manisha.ticket.inventory_service.api.dto.ReserveSeatRequest;
import com.manisha.ticket.inventory_service.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/seats")
public class SeatController {

    private final InventoryService inventoryService;

    public SeatController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/reserve")
    public ResponseEntity<Void> reserveSeats(@Valid @RequestBody ReserveSeatRequest request) {
        inventoryService.reserveSeats(request);
        return ResponseEntity.ok().build();
    }

//    @GetMapping("/show/{showId}")
//    public ResponseEntity<?> seatsForShow(@PathVariable Long showId) {
//        return ResponseEntity.ok(seatRepository.findAll()
//                .stream().filter(s -> s.getShow().getId().equals(showId)).toList());
//    }

}
