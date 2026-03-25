package service;

import util.SeatLockProvider;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BookingExpiryManager {
    private final SeatLockProvider lockProvider;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public BookingExpiryManager(SeatLockProvider lockProvider) {
        this.lockProvider = lockProvider;
    }

    public void start() {
        scheduler.scheduleAtFixedRate(lockProvider::autoExpireLocks, 1, 1, TimeUnit.MINUTES);
    }

    public void stop() {
        scheduler.shutdown();
    }
}
