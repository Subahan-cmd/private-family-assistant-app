package com.syed.private_family_assistant_app.application.health.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.domain.health.dto.CreateHealthMetricRequest;
import com.syed.private_family_assistant_app.domain.health.dto.HealthMetricResponse;
import com.syed.private_family_assistant_app.domain.health.model.HealthMetric;
import com.syed.private_family_assistant_app.domain.health.model.MetricType;
import com.syed.private_family_assistant_app.domain.health.repository.HealthMetricRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Health service implementation for managing health metrics and tracking.
 */
@Service
@Transactional
public class HealthServiceImpl implements HealthService {

    private static final Logger log = LoggerFactory.getLogger(HealthServiceImpl.class);

    private final HealthMetricRepository healthMetricRepository;

    public HealthServiceImpl(HealthMetricRepository healthMetricRepository) {
        this.healthMetricRepository = healthMetricRepository;
    }

    @Override
    public HealthMetricResponse recordMetric(Long familyId, Long userId, CreateHealthMetricRequest request) {
        log.info("Recording health metric for member: {} in family: {}", request.memberId(), familyId);

        HealthMetric metric = HealthMetric.builder()
                .familyId(familyId)
                .memberId(request.memberId())
                .metricType(request.metricType())
                .value(request.value())
                .unit(request.unit())
                .recordedDate(request.recordedDate())
                .recordedBy(userId)
                .notes(request.notes())
                .createdAt(LocalDateTime.now())
                .build();

        HealthMetric savedMetric = healthMetricRepository.save(metric);
        log.info("Health metric recorded with ID: {}", savedMetric.getId());

        return toHealthMetricResponse(savedMetric);
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<HealthMetricResponse> getMemberMetrics(Long familyId, Long memberId, int page, int size) {
        log.debug("Fetching metrics for member: {} (page: {}, size: {})", memberId, page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<HealthMetric> metricsPage = healthMetricRepository.findByFamilyIdAndMemberId(
                familyId, memberId, pageable);

        return PaginationResponse.of(
                metricsPage.stream().map(this::toHealthMetricResponse).toList(),
                page,
                size,
                metricsPage.getTotalElements()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public HealthMetricResponse getLatestMetric(Long memberId, String metricType) {
        log.debug("Fetching latest metric for member: {} of type: {}", memberId, metricType);

        HealthMetric metric = healthMetricRepository.findLatestMetricForMember(
                memberId, MetricType.valueOf(metricType));

        if (metric == null) {
            throw new ResourceNotFoundException("Health Metric", "No metrics found for member: " + memberId);
        }

        return toHealthMetricResponse(metric);
    }

    @Override
    public void deleteMetric(Long metricId, Long userId) {
        log.info("Deleting metric: {} by user: {}", metricId, userId);

        healthMetricRepository.findById(metricId)
                .orElseThrow(() -> new ResourceNotFoundException("Health Metric", String.valueOf(metricId)));

        healthMetricRepository.deleteById(metricId);
        log.info("Metric deleted: {}", metricId);
    }

    private HealthMetricResponse toHealthMetricResponse(HealthMetric metric) {
        return new HealthMetricResponse(
                metric.getId(),
                metric.getFamilyId(),
                metric.getMemberId(),
                metric.getMetricType().getDisplayName(),
                metric.getValue(),
                metric.getUnit(),
                metric.getRecordedDate(),
                metric.getRecordedBy(),
                metric.getNotes(),
                metric.getCreatedAt()
        );
    }
}

