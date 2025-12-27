package com.example.Governance_service.application.service;

import com.example.Governance_service.application.dto.*;
import com.example.Governance_service.domain.enums.ComplianceLevel;
import com.example.Governance_service.domain.enums.PolicyStatus;
import com.example.Governance_service.domain.enums.PolicyType;
import com.example.Governance_service.domain.exception.*;
import com.example.Governance_service.domain.model.GovernancePolicy;
import com.example.Governance_service.infrastructure.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class GovernancePolicyService {

    private final PolicyRepository policyRepository;

    @Autowired
    public GovernancePolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public PolicyDTO createPolicy(CreatePolicyRequest request, String createdBy) {
        if (policyRepository.existsByPolicyCode(request.getPolicyCode())) {
            throw new PolicyAlreadyExistsException(request.getPolicyCode());
        }

        GovernancePolicy policy = new GovernancePolicy(
                request.getPolicyCode(),
                request.getTitle(),
                request.getType(),
                request.getPriority(),
                createdBy
        );

        policy.setDescription(request.getDescription());
        if (request.getRules() != null) {
            policy.setRules(request.getRules());
        }
        if (request.getEffectiveDate() != null) {
            policy.setEffectiveDate(request.getEffectiveDate());
        }
        policy.setExpirationDate(request.getExpirationDate());

        GovernancePolicy savedPolicy = policyRepository.save(policy);
        return convertToDTO(savedPolicy);
    }

    public PolicyDTO updatePolicy(String policyCode, CreatePolicyRequest request, String updatedBy) {
        GovernancePolicy policy = policyRepository.findByPolicyCode(policyCode)
                .orElseThrow(() -> new PolicyNotFoundException(policyCode));

        policy.setTitle(request.getTitle());
        policy.setDescription(request.getDescription());
        policy.setType(request.getType());
        policy.setPriority(request.getPriority());
        if (request.getRules() != null) {
            policy.setRules(request.getRules());
        }
        if (request.getEffectiveDate() != null) {
            policy.setEffectiveDate(request.getEffectiveDate());
        }
        policy.setExpirationDate(request.getExpirationDate());
        policy.setUpdatedBy(updatedBy);
        policy.setUpdatedAt(LocalDateTime.now());

        GovernancePolicy updatedPolicy = policyRepository.save(policy);
        return convertToDTO(updatedPolicy);
    }

    @Transactional(readOnly = true)
    public PolicyDTO getPolicyByCode(String policyCode) {
        GovernancePolicy policy = policyRepository.findByPolicyCode(policyCode)
                .orElseThrow(() -> new PolicyNotFoundException(policyCode));
        return convertToDTO(policy);
    }

    @Transactional(readOnly = true)
    public List<PolicyDTO> getAllPolicies() {
        return policyRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PolicyDTO> getPoliciesByStatus(PolicyStatus status) {
        return policyRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PolicyDTO> getPoliciesByType(PolicyType type) {
        return policyRepository.findByType(type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PolicyDTO> getActivePolicies() {
        return policyRepository.findActivePolicies(PolicyStatus.ACTIVE, LocalDateTime.now()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PolicyDTO activatePolicy(String policyCode, String updatedBy) {
        GovernancePolicy policy = policyRepository.findByPolicyCode(policyCode)
                .orElseThrow(() -> new PolicyNotFoundException(policyCode));

        policy.activate();
        policy.setUpdatedBy(updatedBy);
        policy.setUpdatedAt(LocalDateTime.now());

        GovernancePolicy updatedPolicy = policyRepository.save(policy);
        return convertToDTO(updatedPolicy);
    }

    public PolicyDTO deactivatePolicy(String policyCode, String updatedBy) {
        GovernancePolicy policy = policyRepository.findByPolicyCode(policyCode)
                .orElseThrow(() -> new PolicyNotFoundException(policyCode));

        policy.deactivate();
        policy.setUpdatedBy(updatedBy);
        policy.setUpdatedAt(LocalDateTime.now());

        GovernancePolicy updatedPolicy = policyRepository.save(policy);
        return convertToDTO(updatedPolicy);
    }

    public void deletePolicy(String policyCode) {
        GovernancePolicy policy = policyRepository.findByPolicyCode(policyCode)
                .orElseThrow(() -> new PolicyNotFoundException(policyCode));
        policyRepository.delete(policy);
    }

    public ComplianceCheckResponse checkCompliance(ComplianceCheckRequest request) {
        GovernancePolicy policy = policyRepository.findByPolicyCode(request.getPolicyCode())
                .orElseThrow(() -> new PolicyNotFoundException(request.getPolicyCode()));

        ComplianceCheckResponse response = new ComplianceCheckResponse();
        response.setEntityId(request.getEntityId());
        response.setPolicyCode(request.getPolicyCode());

        if (!policy.isActive()) {
            response.setComplianceLevel(ComplianceLevel.NOT_ASSESSED);
            response.setMessage("Policy is not active");
            return response;
        }

        // Logique de vérification de conformité
        // À personnaliser selon vos besoins métier
        boolean isCompliant = performComplianceCheck(request, policy);

        if (isCompliant) {
            response.setComplianceLevel(ComplianceLevel.COMPLIANT);
            response.setMessage("Entity is compliant with the policy");
        } else {
            response.setComplianceLevel(ComplianceLevel.NON_COMPLIANT);
            response.setMessage("Entity is not compliant with the policy");
            // Ajouter les violations détectées
            response.getViolations().add("Sample violation - customize based on your rules");
        }

        return response;
    }

    private boolean performComplianceCheck(ComplianceCheckRequest request, GovernancePolicy policy) {
        // Implémentez votre logique de vérification de conformité ici
        // Cette méthode peut être étendue pour vérifier différentes règles
        return true; // Placeholder
    }

    @Transactional(readOnly = true)
    public List<PolicyDTO> searchPolicies(String searchTerm) {
        return policyRepository.searchPolicies(searchTerm).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void updateExpiredPolicies() {
        List<GovernancePolicy> expiredPolicies = policyRepository.findExpiredPolicies(LocalDateTime.now());
        for (GovernancePolicy policy : expiredPolicies) {
            policy.setStatus(PolicyStatus.EXPIRED);
            policyRepository.save(policy);
        }
    }

    private PolicyDTO convertToDTO(GovernancePolicy policy) {
        PolicyDTO dto = new PolicyDTO();
        dto.setId(policy.getId());
        dto.setPolicyCode(policy.getPolicyCode());
        dto.setTitle(policy.getTitle());
        dto.setDescription(policy.getDescription());
        dto.setType(policy.getType());
        dto.setStatus(policy.getStatus());
        dto.setPriority(policy.getPriority());
        dto.setRules(policy.getRules());
        dto.setEffectiveDate(policy.getEffectiveDate());
        dto.setExpirationDate(policy.getExpirationDate());
        dto.setCreatedBy(policy.getCreatedBy());
        dto.setCreatedAt(policy.getCreatedAt());
        dto.setUpdatedBy(policy.getUpdatedBy());
        dto.setUpdatedAt(policy.getUpdatedAt());
        return dto;
    }
}