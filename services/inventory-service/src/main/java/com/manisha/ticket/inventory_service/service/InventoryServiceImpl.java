package com.manisha.ticket.inventory_service.service;

import com.manisha.ticket.inventory_service.api.dto.ConfirmBookingRequest;
import com.manisha.ticket.inventory_service.api.dto.CreateShowRequest;
import com.manisha.ticket.inventory_service.api.dto.ReserveSeatRequest;
import com.manisha.ticket.inventory_service.domain.Seat;
import com.manisha.ticket.inventory_service.domain.SeatStatus;
import com.manisha.ticket.inventory_service.domain.Show;
import com.manisha.ticket.inventory_service.repo.SeatRepository;
import com.manisha.ticket.inventory_service.repo.ShowRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    public InventoryServiceImpl(ShowRepository showRepository, SeatRepository seatRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    @Transactional
    public Long createShow(CreateShowRequest request) {
        Show show = new Show();
        show.setShowName(request.showName);
        show = showRepository.save(show);

        for (int i = 1; i <= request.totalSeats; i++) {
            Seat seat = new Seat();
            seat.setSeatNumber("S-" + i);
            seat.setStatus(SeatStatus.AVAILABLE);
            seat.setShow(show);
            seatRepository.save(seat);
        }

        return show.getId();
    }

    @Override
    @Transactional
    public void reserveSeats(ReserveSeatRequest request) {
        Show show = showRepository.findById(request.showId)
                .orElseThrow(() -> new EntityNotFoundException("Show not found: " + request.showId));

        // Get N available seats
        List<Seat> seats = seatRepository.findSeatsByShowAndStatus(
                show.getId(),
                SeatStatus.AVAILABLE,
                PageRequest.of(0, request.seatCount)
        );

        if (seats.size() < request.seatCount) {
            throw new IllegalStateException("Not enough available seats");
        }

        // Reserve them
        for (Seat seat : seats) {
            seat.setStatus(SeatStatus.RESERVED);
            seat.setReservedBy(request.userId);
            seat.setReservationId(request.reservationId);
            seat.setReservedAt(Instant.now());
        }

        seatRepository.saveAll(seats);
    }

    @Override
    @Transactional
    public void confirmBooking(ConfirmBookingRequest request) {
        List<Seat> seats = seatRepository.findByIdIn(request.seatIds);

        if (seats.size() != request.seatIds.size()) {
            throw new EntityNotFoundException("Some seats not found");
        }

        // Mark SOLD
        for (Seat seat : seats) {
            seat.setStatus(SeatStatus.SOLD);
        }

        seatRepository.saveAll(seats);
    }

//    @Override
//    public List<Show> listShows() {
//        return showRepository.findAll();
//    }
//
//    @Override
//    public List<Seat> getSeatsForShow(Long showId) {
//        return seatRepository.findByShowIdOrderByIdAsc(showId);
//    }

}
