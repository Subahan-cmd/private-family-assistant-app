package com.syed.private_family_assistant_app.adapter.api.controller;

import com.syed.private_family_assistant_app.application.task.service.TaskService;
import com.syed.private_family_assistant_app.common.dto.ApiResponse;
import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.task.dto.CreateTaskRequest;
import com.syed.private_family_assistant_app.domain.task.dto.TaskResponse;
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
 * REST Controller for task management endpoints.
 */
@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Tag(name = "Task Management", description = "Task and grocery list management")
@SecurityRequirement(name = "bearer-jwt")
public class TaskController {

    private final TaskService taskService;

    /**
     * Create a new task.
     */
    @PostMapping
    @Operation(summary = "Create task", description = "Create a new task or grocery item")
    public ResponseEntity<ApiResponse<TaskResponse>> createTask(
            @RequestParam Long familyId,
            @Valid @RequestBody CreateTaskRequest request,
            Authentication authentication) {
        TaskResponse response = taskService.createTask(familyId, 1L, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Task created successfully", response));
    }

    /**
     * Get task by ID.
     */
    @GetMapping("/{taskId}")
    @Operation(summary = "Get task", description = "Retrieve task details")
    public ResponseEntity<ApiResponse<TaskResponse>> getTaskById(@PathVariable Long taskId) {
        TaskResponse response = taskService.getTaskById(taskId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get family tasks.
     */
    @GetMapping
    @Operation(summary = "List tasks", description = "Get family tasks with pagination")
    public ResponseEntity<ApiResponse<PaginationResponse<TaskResponse>>> getFamilyTasks(
            @RequestParam Long familyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PaginationResponse<TaskResponse> response = taskService.getFamilyTasks(familyId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get user's assigned tasks.
     */
    @GetMapping("/assigned")
    @Operation(summary = "Get assigned tasks", description = "Get tasks assigned to current user")
    public ResponseEntity<ApiResponse<PaginationResponse<TaskResponse>>> getAssignedTasks(
            @RequestParam Long familyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        PaginationResponse<TaskResponse> response = taskService.getAssignedTasks(familyId, 1L, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Update task.
     */
    @PutMapping("/{taskId}")
    @Operation(summary = "Update task", description = "Update task details")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(
            @PathVariable Long taskId,
            @Valid @RequestBody CreateTaskRequest request,
            Authentication authentication) {
        TaskResponse response = taskService.updateTask(taskId, 1L, request);
        return ResponseEntity.ok(ApiResponse.success("Task updated successfully", response));
    }

    /**
     * Complete a task.
     */
    @PostMapping("/{taskId}/complete")
    @Operation(summary = "Complete task", description = "Mark task as completed")
    public ResponseEntity<ApiResponse<TaskResponse>> completeTask(
            @PathVariable Long taskId,
            Authentication authentication) {
        TaskResponse response = taskService.completeTask(taskId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Task completed successfully", response));
    }

    /**
     * Delete task.
     */
    @DeleteMapping("/{taskId}")
    @Operation(summary = "Delete task", description = "Delete a task")
    public ResponseEntity<ApiResponse<?>> deleteTask(
            @PathVariable Long taskId,
            Authentication authentication) {
        taskService.deleteTask(taskId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Task deleted successfully", null));
    }
}

