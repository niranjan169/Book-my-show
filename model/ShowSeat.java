package model;

import enums.SeatStatus;
import java.time.LocalDateTime;

public class ShowSeat {
    private final String showSeatId;
    private final Seat seat;
    private final Show show;
    private SeatStatus status;
    private final double price;
    private User lockedBy;
    private LocalDateTime lockTime;

    public ShowSeat(String showSeatId, Seat seat, Show show, double price) {
        this.showSeatId = showSeatId;
        this.seat = seat;
        this.show = show;
        this.status = SeatStatus.AVAILABLE;
        this.price = price;
    }

    public String getShowSeatId() { return showSeatId; }
    public Seat getSeat() { return seat; }
    public Show getShow() { return show; }
    public SeatStatus getStatus() { return status; }
    public double getPrice() { return price; }
    public User getLockedBy() { return lockedBy; }
    public LocalDateTime getLockTime() { return lockTime; }

    public synchronized void setStatus(SeatStatus status) { this.status = status; }
    public synchronized void setLockedBy(User user) { this.lockedBy = user; }
    public synchronized void setLockTime(LocalDateTime lockTime) { this.lockTime = lockTime; }

    public synchronized boolean isAvailable() {
        return status == SeatStatus.AVAILABLE;
    }

    public synchronized void lock(User user) {
        this.status = SeatStatus.LOCKED;
        this.lockedBy = user;
        this.lockTime = LocalDateTime.now();
    }

    public synchronized void unlock() {
        this.status = SeatStatus.AVAILABLE;
        this.lockedBy = null;
        this.lockTime = null;
    }

    public synchronized void book() {
        this.status = SeatStatus.BOOKED;
    }
}
