package com.syed.private_family_assistant_app.domain.health.repository;

import com.syed.private_family_assistant_app.domain.health.model.HealthMetric;
import com.syed.private_family_assistant_app.domain.health.model.MetricType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository for HealthMetric entity.
 */
@Repository
public interface HealthMetricRepository extends JpaRepository<HealthMetric, Long> {

    Page<HealthMetric> findByFamilyIdAndMemberId(Long familyId, Long memberId, Pageable pageable);

    Page<HealthMetric> findByFamilyIdAndMemberIdAndMetricType(
            Long familyId, Long memberId, MetricType metricType, Pageable pageable);

    @Query("SELECT h FROM HealthMetric h WHERE h.familyId = ?1 AND h.recordedDate BETWEEN ?2 AND ?3")
    List<HealthMetric> findMetricsInDateRange(Long familyId, LocalDate startDate, LocalDate endDate);

    @Query("SELECT h FROM HealthMetric h WHERE h.memberId = ?1 AND h.metricType = ?2 ORDER BY h.recordedDate DESC LIMIT 1")
    HealthMetric findLatestMetricForMember(Long memberId, MetricType metricType);
}
