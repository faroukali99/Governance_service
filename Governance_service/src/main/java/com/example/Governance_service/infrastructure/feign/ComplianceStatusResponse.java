package com.example.Governance_service.infrastructure.feign;

public class ComplianceStatusResponse {
    private String entityId;
    private String status;
    private double complianceScore;

    public ComplianceStatusResponse() {}

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getComplianceScore() { return complianceScore; }
    public void setComplianceScore(double complianceScore) { this.complianceScore = complianceScore; }
}
