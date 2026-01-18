package com.manisha.ticket.booking_service.service;

import com.manisha.ticket.booking_service.api.dto.*;

public interface BookingService {
    CreateBookingResponse createBooking(CreateBookingRequest request);
    ConfirmBookingResponse confirmBooking(ConfirmBookingRequest request);
    
}
