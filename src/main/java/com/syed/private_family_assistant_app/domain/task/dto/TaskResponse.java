package com.syed.private_family_assistant_app.domain.task.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for task responses.
 */
public record TaskResponse(
        Long id,
        Long familyId,
        String title,
        String description,
        String taskType,
        String status,
        Long createdBy,
        Long assignedTo,
        LocalDate dueDate,
        Integer priority,
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime completedAt
) {}

