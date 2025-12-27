package com.example.Governance_service.domain.exception;

public class ServiceCommunicationException extends GovernanceException {
    public ServiceCommunicationException(String serviceName, Throwable cause) {
        super("Failed to communicate with service: " + serviceName, cause);
    }
}
