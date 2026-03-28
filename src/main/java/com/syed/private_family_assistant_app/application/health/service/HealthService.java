package com.syed.private_family_assistant_app.application.health.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.health.dto.CreateHealthMetricRequest;
import com.syed.private_family_assistant_app.domain.health.dto.HealthMetricResponse;

/**
 * Service interface for health tracking operations.
 */
public interface HealthService {

    /**
     * Record health metric for a family member.
     */
    HealthMetricResponse recordMetric(Long familyId, Long userId, CreateHealthMetricRequest request);

    /**
     * Get health metrics for a member.
     */
    PaginationResponse<HealthMetricResponse> getMemberMetrics(Long familyId, Long memberId, int page, int size);

    /**
     * Get latest metric for a member.
     */
    HealthMetricResponse getLatestMetric(Long memberId, String metricType);

    /**
     * Delete health metric.
     */
    void deleteMetric(Long metricId, Long userId);
}

