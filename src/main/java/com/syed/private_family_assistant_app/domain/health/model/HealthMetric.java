package com.syed.private_family_assistant_app.domain.health.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Health metric entity tracking family members' health information.
 * Records vital signs, measurements, and health-related data.
 */
@Entity
@Table(name = "health_metrics", indexes = {
        @Index(name = "idx_family_id", columnList = "family_id"),
        @Index(name = "idx_user_id", columnList = "recorded_by"),
        @Index(name = "idx_recorded_date", columnList = "recorded_date"),
        @Index(name = "idx_metric_type", columnList = "metric_type")
})
@Data
@NoArgsConstructor
@Schema(hidden = true)
@AllArgsConstructor
@Builder
public class HealthMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long familyId;

    @Column(nullable = false)
    private Long memberId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetricType metricType;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal value;

    @Column(length = 50)
    private String unit;

    @Column(nullable = false)
    private LocalDate recordedDate;

    @Column(nullable = false)
    private Long recordedBy;

    @Column(nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(length = 500)
    private String notes;
}
