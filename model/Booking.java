package model;

import enums.BookingStatus;
import java.time.LocalDateTime;
import java.util.List;

public class Booking {
    private final String bookingId;
    private final User user;
    private final Show show;
    private final List<ShowSeat> seats;
    private final double totalPrice;
    private BookingStatus status;
    private final LocalDateTime createdAt;

    public Booking(String bookingId, User user, Show show, List<ShowSeat> seats, double totalPrice) {
        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.seats = seats;
        this.totalPrice = totalPrice;
        this.status = BookingStatus.CREATED;
        this.createdAt = LocalDateTime.now();
    }

    public String getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Show getShow() { return show; }
    public List<ShowSeat> getSeats() { return seats; }
    public double getTotalPrice() { return totalPrice; }
    public BookingStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public synchronized void setStatus(BookingStatus status) { this.status = status; }
}
