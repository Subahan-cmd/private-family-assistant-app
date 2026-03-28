package com.syed.private_family_assistant_app.domain.reminder.dto;

import java.time.LocalDateTime;

/**
 * DTO for reminder responses.
 */
public record ReminderResponse(
        Long id,
        Long familyId,
        String title,
        String description,
        String reminderType,
        LocalDateTime reminderTime,
        Long createdBy,
        Long assignedTo,
        String status,
        String frequency,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime lastSentAt
) {}

