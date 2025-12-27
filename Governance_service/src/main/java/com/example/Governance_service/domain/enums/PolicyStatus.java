// PolicyStatus.java
package com.example.Governance_service.domain.enums;

public enum PolicyStatus {
    DRAFT("Draft"),
    PENDING_APPROVAL("Pending Approval"),
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    ARCHIVED("Archived"),
    EXPIRED("Expired");

    private final String displayName;

    PolicyStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}