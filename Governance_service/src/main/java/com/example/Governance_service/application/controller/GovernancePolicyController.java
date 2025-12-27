package com.example.Governance_service.application.controller;

import com.example.Governance_service.application.dto.*;
import com.example.Governance_service.application.service.GovernancePolicyService;
import com.example.Governance_service.domain.enums.PolicyStatus;
import com.example.Governance_service.domain.enums.PolicyType;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/governance/policies")
@CrossOrigin(origins = "*")
public class GovernancePolicyController {

    private final GovernancePolicyService policyService;

    @Autowired
    public GovernancePolicyController(GovernancePolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping
    public ResponseEntity<PolicyDTO> createPolicy(
            @Valid @RequestBody CreatePolicyRequest request,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        PolicyDTO policy = policyService.createPolicy(request, userId);
        return new ResponseEntity<>(policy, HttpStatus.CREATED);
    }

    @PutMapping("/{policyCode}")
    public ResponseEntity<PolicyDTO> updatePolicy(
            @PathVariable String policyCode,
            @Valid @RequestBody CreatePolicyRequest request,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        PolicyDTO policy = policyService.updatePolicy(policyCode, request, userId);
        return ResponseEntity.ok(policy);
    }

    @GetMapping("/{policyCode}")
    public ResponseEntity<PolicyDTO> getPolicyByCode(@PathVariable String policyCode) {
        PolicyDTO policy = policyService.getPolicyByCode(policyCode);
        return ResponseEntity.ok(policy);
    }

    @GetMapping
    public ResponseEntity<List<PolicyDTO>> getAllPolicies(
            @RequestParam(required = false) PolicyStatus status,
            @RequestParam(required = false) PolicyType type,
            @RequestParam(required = false) String search) {

        List<PolicyDTO> policies;

        if (search != null && !search.isEmpty()) {
            policies = policyService.searchPolicies(search);
        } else if (status != null && type != null) {
            policies = policyService.getPoliciesByType(type).stream()
                    .filter(p -> p.getStatus() == status)
                    .toList();
        } else if (status != null) {
            policies = policyService.getPoliciesByStatus(status);
        } else if (type != null) {
            policies = policyService.getPoliciesByType(type);
        } else {
            policies = policyService.getAllPolicies();
        }

        return ResponseEntity.ok(policies);
    }

    @GetMapping("/active")
    public ResponseEntity<List<PolicyDTO>> getActivePolicies() {
        List<PolicyDTO> policies = policyService.getActivePolicies();
        return ResponseEntity.ok(policies);
    }

    @PatchMapping("/{policyCode}/activate")
    public ResponseEntity<PolicyDTO> activatePolicy(
            @PathVariable String policyCode,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        PolicyDTO policy = policyService.activatePolicy(policyCode, userId);
        return ResponseEntity.ok(policy);
    }

    @PatchMapping("/{policyCode}/deactivate")
    public ResponseEntity<PolicyDTO> deactivatePolicy(
            @PathVariable String policyCode,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        PolicyDTO policy = policyService.deactivatePolicy(policyCode, userId);
        return ResponseEntity.ok(policy);
    }

    @DeleteMapping("/{policyCode}")
    public ResponseEntity<Void> deletePolicy(@PathVariable String policyCode) {
        policyService.deletePolicy(policyCode);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/compliance/check")
    public ResponseEntity<ComplianceCheckResponse> checkCompliance(
            @RequestBody ComplianceCheckRequest request) {
        ComplianceCheckResponse response = policyService.checkCompliance(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/types")
    public ResponseEntity<PolicyType[]> getPolicyTypes() {
        return ResponseEntity.ok(PolicyType.values());
    }

    @GetMapping("/statuses")
    public ResponseEntity<PolicyStatus[]> getPolicyStatuses() {
        return ResponseEntity.ok(PolicyStatus.values());
    }
}