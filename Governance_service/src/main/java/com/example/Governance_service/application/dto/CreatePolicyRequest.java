// CreatePolicyRequest.java
package com.example.Governance_service.application.dto;

import com.example.Governance_service.domain.enums.PolicyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Set;

public class CreatePolicyRequest {
    @NotBlank(message = "Policy code is required")
    private String policyCode;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Policy type is required")
    private PolicyType type;

    @NotNull(message = "Priority is required")
    private Integer priority;

    private Set<String> rules;

    private LocalDateTime effectiveDate;

    private LocalDateTime expirationDate;

    // Getters et Setters
    public String getPolicyCode() { return policyCode; }
    public void setPolicyCode(String policyCode) { this.policyCode = policyCode; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public PolicyType getType() { return type; }
    public void setType(PolicyType type) { this.type = type; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public Set<String> getRules() { return rules; }
    public void setRules(Set<String> rules) { this.rules = rules; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }

    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }
}

