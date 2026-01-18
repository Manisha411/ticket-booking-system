package com.manisha.ticket.booking_service.service;

import com.manisha.ticket.booking_service.api.dto.ConfirmBookingRequest;
import com.manisha.ticket.booking_service.api.dto.ConfirmBookingResponse;
import com.manisha.ticket.booking_service.api.dto.CreateBookingRequest;
import com.manisha.ticket.booking_service.api.dto.CreateBookingResponse;
import com.manisha.ticket.booking_service.domain.Booking;
import com.manisha.ticket.booking_service.domain.BookingStatus;
import com.manisha.ticket.booking_service.infra.InventoryClient;
import com.manisha.ticket.booking_service.infra.KafkaBookingProducer;
import com.manisha.ticket.booking_service.repo.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final InventoryClient inventoryClient;
    private final KafkaBookingProducer kafkaProducer;

    public BookingServiceImpl(BookingRepository bookingRepository,
                              InventoryClient inventoryClient,
                              KafkaBookingProducer kafkaProducer) {
        this.bookingRepository = bookingRepository;
        this.inventoryClient = inventoryClient;
        this.kafkaProducer = kafkaProducer;
    }

    @Override
    @Transactional
    public CreateBookingResponse createBooking(CreateBookingRequest request) {
        // unique id for inventory reservation tracking (String)
        String bookingId = "book-" + java.util.UUID.randomUUID();
        String reservationId = "resv-" + UUID.randomUUID();

        Booking booking = new Booking();
        booking.setBookingId(bookingId);
        booking.setShowId(request.showId);
        booking.setUserId(request.userId);
        booking.setSeatCount(request.seatCount);
        booking.setStatus(BookingStatus.PENDING);

        bookingRepository.save(booking); // booking.getId() now has DB-generated Long id

        // reserve seats in inventory-service
        // NOTE: inventory-service must be running at localhost:8081 (or your configured URL)
        inventoryClient.reserveSeats(request.showId, request.userId, request.seatCount, reservationId);

        CreateBookingResponse resp = new CreateBookingResponse();
        resp.bookingId = booking.getBookingId();   // ✅ String
        resp.status = booking.getStatus().name();
        resp.seatIds = List.of();
        resp.seatCount = booking.getSeatCount();
        return resp;
    }

    @Override
    @Transactional
    public ConfirmBookingResponse confirmBooking(ConfirmBookingRequest request) {
        Booking booking = bookingRepository.findByBookingId(request.bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + request.bookingId));

        // If you store seatIds later (csv), parse here. For now empty list works.
        List<Long> seatIds = parseSeatIdsCsv(booking.getSeatIdsCsv());

        // confirm booking in inventory-service
        // If your InventoryClient method signature differs, align it accordingly.
        inventoryClient.confirmBooking(booking.getBookingId(), seatIds);

        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);

        // publish kafka event
        kafkaProducer.sendBookingConfirmed(booking.getBookingId());

        ConfirmBookingResponse resp = new ConfirmBookingResponse();
        resp.bookingId = booking.getBookingId();
        resp.status = booking.getStatus().name();
        return resp;
    }

    private List<Long> parseSeatIdsCsv(String csv) {
        if (csv == null || csv.isBlank()) return List.of();
        String[] parts = csv.split(",");
        List<Long> out = new ArrayList<>();
        for (String p : parts) {
            out.add(Long.parseLong(p.trim()));
        }
        return out;
    }
}
