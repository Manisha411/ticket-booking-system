package com.manisha.ticket.booking_service.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB primary key (auto)
    
    @Column(nullable = false, unique = true, length = 64)
    private String bookingId; // business id like "book-xxxx"

//    @Id
//    @Column(length = 64, nullable = false)
//    private String bookingId;


    @Column(nullable = false)
    private Long showId;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private Integer seatCount;

    @Column(length = 2000)
    private String seatIdsCsv;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    // getters/setters
    public Long getId() { return id; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public Long getShowId() { return showId; }
    public void setShowId(Long showId) { this.showId = showId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public Integer getSeatCount() { return seatCount; }
    public void setSeatCount(Integer seatCount) { this.seatCount = seatCount; }

    public String getSeatIdsCsv() { return seatIdsCsv; }
    public void setSeatIdsCsv(String seatIdsCsv) { this.seatIdsCsv = seatIdsCsv; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
