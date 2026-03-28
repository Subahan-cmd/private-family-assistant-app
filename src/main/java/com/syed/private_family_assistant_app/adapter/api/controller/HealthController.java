package com.syed.private_family_assistant_app.adapter.api.controller;

import com.syed.private_family_assistant_app.application.health.service.HealthService;
import com.syed.private_family_assistant_app.common.dto.ApiResponse;
import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.health.dto.CreateHealthMetricRequest;
import com.syed.private_family_assistant_app.domain.health.dto.HealthMetricResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for health tracking endpoints.
 */
@RestController
@RequestMapping("/v1/health")
@RequiredArgsConstructor
@Tag(name = "Health Tracking", description = "Family health metrics and wellness tracking")
@SecurityRequirement(name = "bearer-jwt")
public class HealthController {

    private final HealthService healthService;

    /**
     * Record health metric.
     */
    @PostMapping("/metrics")
    @Operation(summary = "Record metric", description = "Record a new health metric")
    public ResponseEntity<ApiResponse<HealthMetricResponse>> recordMetric(
            @RequestParam Long familyId,
            @Valid @RequestBody CreateHealthMetricRequest request,
            Authentication authentication) {
        HealthMetricResponse response = healthService.recordMetric(familyId, 1L, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Metric recorded successfully", response));
    }

    /**
     * Get member health metrics.
     */
    @GetMapping("/metrics/member/{memberId}")
    @Operation(summary = "Get member metrics", description = "Get all health metrics for a family member")
    public ResponseEntity<ApiResponse<PaginationResponse<HealthMetricResponse>>> getMemberMetrics(
            @RequestParam Long familyId,
            @PathVariable Long memberId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PaginationResponse<HealthMetricResponse> response = healthService.getMemberMetrics(familyId, memberId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get latest metric.
     */
    @GetMapping("/metrics/latest/{metricType}")
    @Operation(summary = "Get latest metric", description = "Get the latest recorded metric of a specific type")
    public ResponseEntity<ApiResponse<HealthMetricResponse>> getLatestMetric(
            @RequestParam Long memberId,
            @PathVariable String metricType) {
        HealthMetricResponse response = healthService.getLatestMetric(memberId, metricType);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Delete metric.
     */
    @DeleteMapping("/metrics/{metricId}")
    @Operation(summary = "Delete metric", description = "Delete a health metric record")
    public ResponseEntity<ApiResponse<?>> deleteMetric(
            @PathVariable Long metricId,
            Authentication authentication) {
        healthService.deleteMetric(metricId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Metric deleted successfully", null));
    }
}

