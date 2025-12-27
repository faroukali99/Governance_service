// AuditServiceClient.java
package com.example.Governance_service.infrastructure.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "audit-service", url = "${services.audit-service.url:http://localhost:8082}")
public interface AuditServiceClient {

    @PostMapping("/api/audit/log")
    void logAuditEvent(@RequestBody AuditLogRequest request);
}