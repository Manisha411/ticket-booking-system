package com.manisha.ticket.payment_service.api;

import com.manisha.ticket.payment_service.domain.Payment;
import com.manisha.ticket.payment_service.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public Payment create(@RequestBody CreatePaymentRequest req) {
        return service.createPayment(req.bookingId, req.amountCents);
    }

    @GetMapping("/{id}")
    public Payment get(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/latest")
    public Payment latest(@RequestParam String bookingId) {
        return service.latestForBooking(bookingId);
    }

    static class CreatePaymentRequest {
        public String bookingId;
        public int amountCents;
    }
}
