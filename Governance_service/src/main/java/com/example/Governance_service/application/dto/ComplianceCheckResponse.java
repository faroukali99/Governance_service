package com.example.Governance_service.application.dto;

import com.example.Governance_service.domain.enums.ComplianceLevel;

import java.util.ArrayList;
import java.util.List;

public class ComplianceCheckResponse {
    private String entityId;
    private String policyCode;
    private ComplianceLevel complianceLevel;
    private List<String> violations = new ArrayList<>();
    private String message;

    public ComplianceCheckResponse() {}

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getPolicyCode() { return policyCode; }
    public void setPolicyCode(String policyCode) { this.policyCode = policyCode; }

    public ComplianceLevel getComplianceLevel() { return complianceLevel; }
    public void setComplianceLevel(ComplianceLevel complianceLevel) { this.complianceLevel = complianceLevel; }

    public List<String> getViolations() { return violations; }
    public void setViolations(List<String> violations) { this.violations = violations; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
