package com.syed.private_family_assistant_app.application.reminder.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.reminder.dto.CreateReminderRequest;
import com.syed.private_family_assistant_app.domain.reminder.dto.ReminderResponse;

/**
 * Service interface for reminder and notification management.
 */
public interface ReminderService {

    /**
     * Create a new reminder.
     */
    ReminderResponse createReminder(Long familyId, Long userId, CreateReminderRequest request);

    /**
     * Get reminder by ID.
     */
    ReminderResponse getReminderById(Long reminderId);

    /**
     * Get family reminders with pagination.
     */
    PaginationResponse<ReminderResponse> getFamilyReminders(Long familyId, int page, int size);

    /**
     * Get user's assigned reminders.
     */
    PaginationResponse<ReminderResponse> getAssignedReminders(Long userId, int page, int size);

    /**
     * Update reminder.
     */
    ReminderResponse updateReminder(Long reminderId, Long userId, CreateReminderRequest request);

    /**
     * Send pending reminders.
     */
    void sendPendingReminders();

    /**
     * Delete reminder.
     */
    void deleteReminder(Long reminderId, Long userId);
}

