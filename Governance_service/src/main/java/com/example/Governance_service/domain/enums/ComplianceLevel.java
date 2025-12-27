// ComplianceLevel.java
package com.example.Governance_service.domain.enums;

public enum ComplianceLevel {
    COMPLIANT("Compliant"),
    PARTIALLY_COMPLIANT("Partially Compliant"),
    NON_COMPLIANT("Non-Compliant"),
    NOT_ASSESSED("Not Assessed");

    private final String displayName;

    ComplianceLevel(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}