package com.manisha.ticket.payment_service.service;

import com.manisha.ticket.payment_service.domain.Payment;
import com.manisha.ticket.payment_service.repo.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    public Payment createPayment(String bookingId, int amountCents) {
        Payment p = new Payment();
        p.setPaymentId("pay-" + java.util.UUID.randomUUID());
        p.setBookingId(bookingId);
        p.setAmountCents(amountCents);
        p.setStatus("SUCCESS");
        return repo.save(p);
    }

    public Payment getById(String paymentId) {
        return repo.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment latestForBooking(String bookingId) {
        return repo.findTopByBookingIdOrderByCreatedAtDesc(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
