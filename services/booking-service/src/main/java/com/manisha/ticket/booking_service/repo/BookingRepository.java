package com.manisha.ticket.booking_service.repo;

import com.manisha.ticket.booking_service.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingId(String bookingId);
}
