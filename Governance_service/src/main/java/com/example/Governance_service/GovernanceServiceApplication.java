package com.example.Governance_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GovernanceServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GovernanceServiceApplication.class, args);
	}

}
