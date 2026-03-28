package com.syed.private_family_assistant_app.domain.task.dto;

import com.syed.private_family_assistant_app.domain.task.model.TaskType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * DTO for task creation/update requests.
 */
public record CreateTaskRequest(
        @NotBlank(message = "Title is required")
        @Size(min = 3, max = 255, message = "Title must be between 3 and 255 characters")
        String title,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @NotNull(message = "Task type is required")
        TaskType taskType,

        LocalDate dueDate,

        Long assignedTo,

        @Min(value = 1, message = "Priority must be between 1 and 3")
        @Max(value = 3, message = "Priority must be between 1 and 3")
        Integer priority,

        @Size(max = 500, message = "Notes must not exceed 500 characters")
        String notes
) {}
