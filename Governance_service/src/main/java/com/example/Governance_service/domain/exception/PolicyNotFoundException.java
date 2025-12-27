package com.example.Governance_service.domain.exception;

public class PolicyNotFoundException extends GovernanceException {
    public PolicyNotFoundException(String policyCode) {
        super("Policy not found with code: " + policyCode);
    }

    public PolicyNotFoundException(Long id) {
        super("Policy not found with id: " + id);
    }
}
