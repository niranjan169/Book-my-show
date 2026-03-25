package model;

import java.time.LocalDateTime;

public class AuditLog {
    private final String id;
    private final String action;
    private final LocalDateTime timestamp;
    private final String userId;
    private final String details;

    public AuditLog(String id, String action, String userId, String details) {
        this.id = id;
        this.action = action;
        this.timestamp = LocalDateTime.now();
        this.userId = userId;
        this.details = details;
    }

    public String getId() { return id; }
    public String getAction() { return action; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getUserId() { return userId; }
    public String getDetails() { return details; }

    @Override
    public String toString() {
        return String.format("[%s] Action: %s | User: %s | Details: %s", timestamp, action, userId, details);
    }
}
