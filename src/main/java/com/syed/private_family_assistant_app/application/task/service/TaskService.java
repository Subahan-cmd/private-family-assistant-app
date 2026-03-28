package com.syed.private_family_assistant_app.application.task.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.task.dto.CreateTaskRequest;
import com.syed.private_family_assistant_app.domain.task.dto.TaskResponse;

/**
 * Service interface for task management operations.
 */
public interface TaskService {

    /**
     * Create a new task.
     */
    TaskResponse createTask(Long familyId, Long userId, CreateTaskRequest request);

    /**
     * Get task by ID.
     */
    TaskResponse getTaskById(Long taskId);

    /**
     * Get family tasks with pagination.
     */
    PaginationResponse<TaskResponse> getFamilyTasks(Long familyId, int page, int size);

    /**
     * Get user's assigned tasks.
     */
    PaginationResponse<TaskResponse> getAssignedTasks(Long familyId, Long userId, int page, int size);

    /**
     * Update task.
     */
    TaskResponse updateTask(Long taskId, Long userId, CreateTaskRequest request);

    /**
     * Mark task as completed.
     */
    TaskResponse completeTask(Long taskId, Long userId);

    /**
     * Delete task.
     */
    void deleteTask(Long taskId, Long userId);
}

