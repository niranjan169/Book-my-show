package util;

import model.ShowSeat;
import model.User;
import enums.SeatStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SeatLockProvider {
    private final long lockTimeoutInMinutes;
    private final Map<String, ShowSeat> lockedSeats = new ConcurrentHashMap<>();

    public SeatLockProvider(long lockTimeoutInMinutes) {
        this.lockTimeoutInMinutes = lockTimeoutInMinutes;
    }

    public synchronized boolean lockSeats(List<ShowSeat> seats, User user) {
        for (ShowSeat seat : seats) {
            if (!seat.isAvailable()) {
                return false;
            }
        }
        for (ShowSeat seat : seats) {
            seat.lock(user);
            lockedSeats.put(seat.getShowSeatId(), seat);
        }
        return true;
    }

    public synchronized void unlockSeats(List<ShowSeat> seats) {
        for (ShowSeat seat : seats) {
            seat.unlock();
            lockedSeats.remove(seat.getShowSeatId());
        }
    }

    public synchronized void validateLock(ShowSeat seat, User user) throws Exception {
        if (seat.getStatus() != SeatStatus.LOCKED || !seat.getLockedBy().equals(user)) {
             throw new Exception("Lock is invalid or expired for seat: " + seat.getShowSeatId());
        }
    }

    public synchronized void autoExpireLocks() {
        LocalDateTime now = LocalDateTime.now();
        lockedSeats.values().removeIf(seat -> {
            if (seat.getStatus() == SeatStatus.LOCKED && 
                seat.getLockTime().plusMinutes(lockTimeoutInMinutes).isBefore(now)) {
                System.out.println("Expiring lock for seat: " + seat.getShowSeatId());
                seat.unlock();
                return true;
            }
            return false;
        });
    }
}
