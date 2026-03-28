package com.syed.private_family_assistant_app.domain.health.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for health metric responses.
 */
public record HealthMetricResponse(
        Long id,
        Long familyId,
        Long memberId,
        String metricType,
        BigDecimal value,
        String unit,
        LocalDate recordedDate,
        Long recordedBy,
        String notes,
        LocalDateTime createdAt
) {}

