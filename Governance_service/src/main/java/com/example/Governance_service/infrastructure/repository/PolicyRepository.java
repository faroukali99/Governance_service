package com.example.Governance_service.infrastructure.repository;

import com.example.Governance_service.domain.enums.PolicyStatus;
import com.example.Governance_service.domain.enums.PolicyType;
import com.example.Governance_service.domain.model.GovernancePolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PolicyRepository extends JpaRepository<GovernancePolicy, Long> {

    Optional<GovernancePolicy> findByPolicyCode(String policyCode);

    List<GovernancePolicy> findByStatus(PolicyStatus status);

    List<GovernancePolicy> findByType(PolicyType type);

    List<GovernancePolicy> findByTypeAndStatus(PolicyType type, PolicyStatus status);

    @Query("SELECT p FROM GovernancePolicy p WHERE p.status = :status " +
            "AND p.effectiveDate <= :currentDate " +
            "AND (p.expirationDate IS NULL OR p.expirationDate > :currentDate)")
    List<GovernancePolicy> findActivePolicies(
            @Param("status") PolicyStatus status,
            @Param("currentDate") LocalDateTime currentDate
    );

    @Query("SELECT p FROM GovernancePolicy p WHERE p.type = :type " +
            "AND p.status = 'ACTIVE' " +
            "AND p.effectiveDate <= :currentDate " +
            "AND (p.expirationDate IS NULL OR p.expirationDate > :currentDate) " +
            "ORDER BY p.priority DESC")
    List<GovernancePolicy> findActivePoliciesByType(
            @Param("type") PolicyType type,
            @Param("currentDate") LocalDateTime currentDate
    );

    boolean existsByPolicyCode(String policyCode);

    @Query("SELECT p FROM GovernancePolicy p WHERE p.expirationDate IS NOT NULL " +
            "AND p.expirationDate < :currentDate AND p.status != 'EXPIRED'")
    List<GovernancePolicy> findExpiredPolicies(@Param("currentDate") LocalDateTime currentDate);

    List<GovernancePolicy> findByCreatedBy(String createdBy);

    @Query("SELECT p FROM GovernancePolicy p WHERE " +
            "LOWER(p.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.policyCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<GovernancePolicy> searchPolicies(@Param("searchTerm") String searchTerm);
}