
// ComplianceServiceClient.java
package com.example.Governance_service.infrastructure.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "compliance-service", url = "${services.compliance-service.url:http://localhost:8083}")
public interface ComplianceServiceClient {

    @PostMapping("/api/compliance/evaluate")
    ComplianceEvaluationResponse evaluateCompliance(@RequestBody ComplianceEvaluationRequest request);

    @GetMapping("/api/compliance/entity/{entityId}")
    ComplianceStatusResponse getComplianceStatus(@PathVariable("entityId") String entityId);
}


