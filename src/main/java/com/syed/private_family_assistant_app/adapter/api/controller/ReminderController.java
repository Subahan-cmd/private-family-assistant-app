package com.syed.private_family_assistant_app.adapter.api.controller;

import com.syed.private_family_assistant_app.application.reminder.service.ReminderService;
import com.syed.private_family_assistant_app.common.dto.ApiResponse;
import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.reminder.dto.CreateReminderRequest;
import com.syed.private_family_assistant_app.domain.reminder.dto.ReminderResponse;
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
 * REST Controller for reminder and notification endpoints.
 */
@RestController
@RequestMapping("/v1/reminders")
@RequiredArgsConstructor
@Tag(name = "Reminders & Notifications", description = "Family reminders and notifications management")
@SecurityRequirement(name = "bearer-jwt")
public class ReminderController {

    private final ReminderService reminderService;

    /**
     * Create a new reminder.
     */
    @PostMapping
    @Operation(summary = "Create reminder", description = "Create a new reminder or notification")
    public ResponseEntity<ApiResponse<ReminderResponse>> createReminder(
            @RequestParam Long familyId,
            @Valid @RequestBody CreateReminderRequest request,
            Authentication authentication) {
        ReminderResponse response = reminderService.createReminder(familyId, 1L, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Reminder created successfully", response));
    }

    /**
     * Get reminder by ID.
     */
    @GetMapping("/{reminderId}")
    @Operation(summary = "Get reminder", description = "Retrieve reminder details")
    public ResponseEntity<ApiResponse<ReminderResponse>> getReminderById(@PathVariable Long reminderId) {
        ReminderResponse response = reminderService.getReminderById(reminderId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get family reminders.
     */
    @GetMapping
    @Operation(summary = "List family reminders", description = "Get reminders for a family with pagination")
    public ResponseEntity<ApiResponse<PaginationResponse<ReminderResponse>>> getFamilyReminders(
            @RequestParam Long familyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PaginationResponse<ReminderResponse> response = reminderService.getFamilyReminders(familyId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get assigned reminders.
     */
    @GetMapping("/assigned")
    @Operation(summary = "Get assigned reminders", description = "Get reminders assigned to current user")
    public ResponseEntity<ApiResponse<PaginationResponse<ReminderResponse>>> getAssignedReminders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        PaginationResponse<ReminderResponse> response = reminderService.getAssignedReminders(1L, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Update reminder.
     */
    @PutMapping("/{reminderId}")
    @Operation(summary = "Update reminder", description = "Update reminder details")
    public ResponseEntity<ApiResponse<ReminderResponse>> updateReminder(
            @PathVariable Long reminderId,
            @Valid @RequestBody CreateReminderRequest request,
            Authentication authentication) {
        ReminderResponse response = reminderService.updateReminder(reminderId, 1L, request);
        return ResponseEntity.ok(ApiResponse.success("Reminder updated successfully", response));
    }

    /**
     * Delete reminder.
     */
    @DeleteMapping("/{reminderId}")
    @Operation(summary = "Delete reminder", description = "Delete a reminder")
    public ResponseEntity<ApiResponse<?>> deleteReminder(
            @PathVariable Long reminderId,
            Authentication authentication) {
        reminderService.deleteReminder(reminderId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Reminder deleted successfully", null));
    }
}

