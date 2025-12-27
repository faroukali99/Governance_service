package com.example.Governance_service.application.apitest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Governance Service");
        response.put("timestamp", LocalDateTime.now());
        response.put("message", "Service is running successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> serviceInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "Governance Service");
        info.put("version", "1.0.0");
        info.put("description", "Policy and Compliance Management Service");
        info.put("features", new String[]{
                "Policy Management",
                "Compliance Checking",
                "Inter-Service Communication",
                "Audit Logging Integration"
        });
        return ResponseEntity.ok(info);
    }
}