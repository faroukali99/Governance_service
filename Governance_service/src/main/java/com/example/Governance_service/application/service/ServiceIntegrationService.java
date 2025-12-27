package com.example.Governance_service.application.service;

import com.example.Governance_service.domain.exception.ServiceCommunicationException;
import com.example.Governance_service.infrastructure.feign.*;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceIntegrationService {

    private final UserServiceClient userServiceClient;
    private final AuditServiceClient auditServiceClient;
    private final ComplianceServiceClient complianceServiceClient;

    @Autowired
    public ServiceIntegrationService(
            UserServiceClient userServiceClient,
            AuditServiceClient auditServiceClient,
            ComplianceServiceClient complianceServiceClient) {
        this.userServiceClient = userServiceClient;
        this.auditServiceClient = auditServiceClient;
        this.complianceServiceClient = complianceServiceClient;
    }

    public UserResponse getUserDetails(String userId) {
        try {
            return userServiceClient.getUserById(userId);
        } catch (FeignException e) {
            throw new ServiceCommunicationException("user-service", e);
        }
    }

    public UserRolesResponse getUserRoles(String userId) {
        try {
            return userServiceClient.getUserRoles(userId);
        } catch (FeignException e) {
            throw new ServiceCommunicationException("user-service", e);
        }
    }

    public void logAuditEvent(String eventType, String entityType, String entityId,
                              String userId, String action, String description) {
        try {
            AuditLogRequest request = new AuditLogRequest();
            request.setEventType(eventType);
            request.setEntityType(entityType);
            request.setEntityId(entityId);
            request.setUserId(userId);
            request.setAction(action);
            request.setDescription(description);

            auditServiceClient.logAuditEvent(request);
        } catch (FeignException e) {
            // Log l'erreur mais ne bloque pas l'opération principale
            System.err.println("Failed to log audit event: " + e.getMessage());
        }
    }

    public ComplianceEvaluationResponse evaluateCompliance(
            String entityId, String entityType, String policyCode) {
        try {
            ComplianceEvaluationRequest request = new ComplianceEvaluationRequest();
            request.setEntityId(entityId);
            request.setEntityType(entityType);
            request.setPolicyCode(policyCode);

            return complianceServiceClient.evaluateCompliance(request);
        } catch (FeignException e) {
            throw new ServiceCommunicationException("compliance-service", e);
        }
    }

    public ComplianceStatusResponse getComplianceStatus(String entityId) {
        try {
            return complianceServiceClient.getComplianceStatus(entityId);
        } catch (FeignException e) {
            throw new ServiceCommunicationException("compliance-service", e);
        }
    }

    public boolean hasUserPermission(String userId, String permission) {
        try {
            UserRolesResponse rolesResponse = getUserRoles(userId);
            return rolesResponse.getRoles().contains(permission) ||
                    rolesResponse.getRoles().contains("ADMIN");
        } catch (Exception e) {
            System.err.println("Failed to check user permission: " + e.getMessage());
            return false;
        }
    }
}