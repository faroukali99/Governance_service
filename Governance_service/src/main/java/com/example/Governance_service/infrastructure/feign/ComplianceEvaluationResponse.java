package com.example.Governance_service.infrastructure.feign;

import java.util.List;

public class ComplianceEvaluationResponse {
    private String entityId;
    private String policyCode;
    private boolean compliant;
    private List<String> issues;

    public ComplianceEvaluationResponse() {}

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getPolicyCode() { return policyCode; }
    public void setPolicyCode(String policyCode) { this.policyCode = policyCode; }

    public boolean isCompliant() { return compliant; }
    public void setCompliant(boolean compliant) { this.compliant = compliant; }

    public List<String> getIssues() { return issues; }
    public void setIssues(List<String> issues) { this.issues = issues; }
}
