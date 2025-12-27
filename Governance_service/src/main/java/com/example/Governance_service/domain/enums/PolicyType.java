// PolicyType.java
package com.example.Governance_service.domain.enums;

public enum PolicyType {
    SECURITY("Security Policy"),
    COMPLIANCE("Compliance Policy"),
    DATA_PROTECTION("Data Protection Policy"),
    ACCESS_CONTROL("Access Control Policy"),
    AUDIT("Audit Policy"),
    RISK_MANAGEMENT("Risk Management Policy"),
    OPERATIONAL("Operational Policy");

    private final String displayName;

    PolicyType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}



