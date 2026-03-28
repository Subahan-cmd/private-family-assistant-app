package com.syed.private_family_assistant_app.domain.health.dto;

import com.syed.private_family_assistant_app.domain.health.model.MetricType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO for health metric creation/update requests.
 */
public record CreateHealthMetricRequest(
        @NotNull(message = "Member ID is required")
        Long memberId,

        @NotNull(message = "Metric type is required")
        MetricType metricType,

        @NotNull(message = "Value is required")
        @DecimalMin(value = "0.01", message = "Value must be greater than 0")
        BigDecimal value,

        @Size(max = 50, message = "Unit must not exceed 50 characters")
        String unit,

        @NotNull(message = "Recorded date is required")
        @PastOrPresent(message = "Recorded date cannot be in the future")
        LocalDate recordedDate,

        @Size(max = 500, message = "Notes must not exceed 500 characters")
        String notes
) {}
