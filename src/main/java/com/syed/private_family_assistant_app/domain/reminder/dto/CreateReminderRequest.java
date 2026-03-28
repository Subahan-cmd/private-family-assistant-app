package com.syed.private_family_assistant_app.domain.reminder.dto;

import com.syed.private_family_assistant_app.domain.reminder.model.ReminderFrequency;
import com.syed.private_family_assistant_app.domain.reminder.model.ReminderType;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

/**
 * DTO for reminder creation/update requests.
 */
public record CreateReminderRequest(
        @NotBlank(message = "Title is required")
        @Size(min = 3, max = 255, message = "Title must be between 3 and 255 characters")
        String title,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @NotNull(message = "Reminder type is required")
        ReminderType reminderType,

        @NotNull(message = "Reminder time is required")
        @FutureOrPresent(message = "Reminder time must be in the future or present")
        LocalDateTime reminderTime,

        Long assignedTo,

        ReminderFrequency frequency
) {}
