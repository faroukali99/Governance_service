package com.example.Governance_service.infrastructure.feign;

import java.time.LocalDateTime;

public class AuditLogRequest {
    private String eventType;
    private String entityType;
    private String entityId;
    private String userId;
    private String action;
    private String description;
    private LocalDateTime timestamp;

    public AuditLogRequest() {
        this.timestamp = LocalDateTime.now();
    }

    // Getters et Setters
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
