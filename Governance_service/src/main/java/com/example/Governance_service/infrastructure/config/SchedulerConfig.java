

// SchedulerConfig.java
package com.example.Governance_service.infrastructure.config;

import com.example.Governance_service.application.service.GovernancePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
public class SchedulerConfig {

    private final GovernancePolicyService policyService;

    @Autowired
    public SchedulerConfig(GovernancePolicyService policyService) {
        this.policyService = policyService;
    }

    // Exécuté tous les jours à minuit pour mettre à jour les politiques expirées
    @Scheduled(cron = "0 0 0 * * ?")
    public void updateExpiredPolicies() {
        policyService.updateExpiredPolicies();
    }
}