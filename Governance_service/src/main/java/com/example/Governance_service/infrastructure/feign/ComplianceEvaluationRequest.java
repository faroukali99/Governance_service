package com.example.Governance_service.infrastructure.feign;

public class ComplianceEvaluationRequest {
    private String entityId;
    private String entityType;
    private String policyCode;

    public ComplianceEvaluationRequest() {}

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public String getPolicyCode() { return policyCode; }
    public void setPolicyCode(String policyCode) { this.policyCode = policyCode; }
}
