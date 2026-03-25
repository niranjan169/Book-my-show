package service;

import model.AuditLog;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AuditService {
    private final List<AuditLog> logs = new ArrayList<>();

    public void logAction(String action, String userId, String details) {
        AuditLog log = new AuditLog(UUID.randomUUID().toString(), action, userId, details);
        logs.add(log);
        System.out.println("AUDIT: " + log);
    }

    public List<AuditLog> getLogs() {
        return new ArrayList<>(logs);
    }
}
