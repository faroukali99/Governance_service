package com.example.Governance_service.domain.exception;

public class PolicyAlreadyExistsException extends GovernanceException {
    public PolicyAlreadyExistsException(String policyCode) {
        super("Policy already exists with code: " + policyCode);
    }
}
