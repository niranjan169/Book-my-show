package patterns.singleton;

import service.AuditService;
import patterns.observer.NotificationService;

public class BookingManager {
    private static BookingManager instance;
    private final AuditService auditService;
    private final NotificationService notificationService;

    private BookingManager() {
        this.auditService = new AuditService();
        this.notificationService = new NotificationService();
    }

    public static synchronized BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    public AuditService getAuditService() { return auditService; }
    public NotificationService getNotificationService() { return notificationService; }
}
