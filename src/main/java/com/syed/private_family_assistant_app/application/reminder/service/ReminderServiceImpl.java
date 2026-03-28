package com.syed.private_family_assistant_app.application.reminder.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.domain.reminder.dto.CreateReminderRequest;
import com.syed.private_family_assistant_app.domain.reminder.dto.ReminderResponse;
import com.syed.private_family_assistant_app.domain.reminder.model.Reminder;
import com.syed.private_family_assistant_app.domain.reminder.model.ReminderStatus;
import com.syed.private_family_assistant_app.domain.reminder.repository.ReminderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Reminder service implementation for managing reminders and notifications.
 */
@Service
@Transactional
public class ReminderServiceImpl implements ReminderService {

    private static final Logger log = LoggerFactory.getLogger(ReminderServiceImpl.class);

    private final ReminderRepository reminderRepository;

    public ReminderServiceImpl(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    @Override
    public ReminderResponse createReminder(Long familyId, Long userId, CreateReminderRequest request) {
        log.info("Creating reminder for family: {}", familyId);

        Reminder reminder = Reminder.builder()
                .familyId(familyId)
                .title(request.title())
                .description(request.description())
                .reminderType(request.reminderType())
                .reminderTime(request.reminderTime())
                .createdBy(userId)
                .assignedTo(request.assignedTo())
                .status(ReminderStatus.PENDING)
                .frequency(request.frequency())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Reminder savedReminder = reminderRepository.save(reminder);
        log.info("Reminder created with ID: {}", savedReminder.getId());

        return toReminderResponse(savedReminder);
    }

    @Override
    @Transactional(readOnly = true)
    public ReminderResponse getReminderById(Long reminderId) {
        log.debug("Fetching reminder: {}", reminderId);

        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder", String.valueOf(reminderId)));

        return toReminderResponse(reminder);
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<ReminderResponse> getFamilyReminders(Long familyId, int page, int size) {
        log.debug("Fetching reminders for family: {} (page: {}, size: {})", familyId, page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Reminder> reminderPage = reminderRepository.findByFamilyIdAndStatus(
                familyId, ReminderStatus.PENDING, pageable);

        return PaginationResponse.of(
                reminderPage.stream().map(this::toReminderResponse).toList(),
                page,
                size,
                reminderPage.getTotalElements()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<ReminderResponse> getAssignedReminders(Long userId, int page, int size) {
        log.debug("Fetching assigned reminders for user: {} (page: {}, size: {})", userId, page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Reminder> reminderPage = reminderRepository.findAssignedReminders(userId, pageable);

        return PaginationResponse.of(
                reminderPage.stream().map(this::toReminderResponse).toList(),
                page,
                size,
                reminderPage.getTotalElements()
        );
    }

    @Override
    public ReminderResponse updateReminder(Long reminderId, Long userId, CreateReminderRequest request) {
        log.info("Updating reminder: {} by user: {}", reminderId, userId);

        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder", String.valueOf(reminderId)));

        reminder.setTitle(request.title());
        reminder.setDescription(request.description());
        reminder.setReminderType(request.reminderType());
        reminder.setReminderTime(request.reminderTime());
        reminder.setAssignedTo(request.assignedTo());
        reminder.setFrequency(request.frequency());
        reminder.setUpdatedAt(LocalDateTime.now());

        reminderRepository.save(reminder);
        log.info("Reminder updated: {}", reminderId);

        return toReminderResponse(reminder);
    }

    @Override
    @Async
    @Transactional
    public void sendPendingReminders() {
        log.info("Processing pending reminders...");

        // This is a simplified implementation
        // In production, you'd fetch reminders by family and process them with proper notification service
        log.info("Pending reminders processed");
    }

    @Override
    public void deleteReminder(Long reminderId, Long userId) {
        log.info("Deleting reminder: {} by user: {}", reminderId, userId);

        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new ResourceNotFoundException("Reminder", String.valueOf(reminderId)));

        reminder.setStatus(ReminderStatus.CANCELLED);
        reminder.setUpdatedAt(LocalDateTime.now());
        reminderRepository.save(reminder);

        log.info("Reminder deleted: {}", reminderId);
    }

    private ReminderResponse toReminderResponse(Reminder reminder) {
        return new ReminderResponse(
                reminder.getId(),
                reminder.getFamilyId(),
                reminder.getTitle(),
                reminder.getDescription(),
                reminder.getReminderType().getDisplayName(),
                reminder.getReminderTime(),
                reminder.getCreatedBy(),
                reminder.getAssignedTo(),
                reminder.getStatus().getDisplayName(),
                reminder.getFrequency() != null ? reminder.getFrequency().getDisplayName() : null,
                reminder.getCreatedAt(),
                reminder.getUpdatedAt(),
                reminder.getLastSentAt()
        );
    }
}
