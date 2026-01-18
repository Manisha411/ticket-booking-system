package com.manisha.ticket.inventory_service.service;

import com.manisha.ticket.inventory_service.api.dto.ConfirmBookingRequest;
import com.manisha.ticket.inventory_service.api.dto.CreateShowRequest;
import com.manisha.ticket.inventory_service.api.dto.ReserveSeatRequest;

public interface InventoryService {
    Long createShow(CreateShowRequest request);
    void reserveSeats(ReserveSeatRequest request);
    void confirmBooking(ConfirmBookingRequest request);
//    List<Show> listShows();
//    List<Seat> getSeatsForShow(Long showId);

}
