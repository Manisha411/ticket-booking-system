package com.manisha.ticket.inventory_service.api;

import com.manisha.ticket.inventory_service.api.dto.CreateShowRequest;
import com.manisha.ticket.inventory_service.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shows")
public class ShowController {

    private final InventoryService inventoryService;

    public ShowController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public ResponseEntity<Long> createShow(@Valid @RequestBody CreateShowRequest request) {
        Long showId = inventoryService.createShow(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(showId);
    }


//    @GetMapping
//    public ResponseEntity<?> listShows() {
//        return ResponseEntity.ok(showRepository.findAll());
//    }
//
//}

}
