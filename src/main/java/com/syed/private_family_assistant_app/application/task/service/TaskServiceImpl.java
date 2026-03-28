package com.syed.private_family_assistant_app.application.task.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.domain.task.dto.CreateTaskRequest;
import com.syed.private_family_assistant_app.domain.task.dto.TaskResponse;
import com.syed.private_family_assistant_app.domain.task.model.FamilyTask;
import com.syed.private_family_assistant_app.domain.task.model.TaskStatus;
import com.syed.private_family_assistant_app.domain.task.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Task service implementation for managing family tasks.
 */
@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskServiceImpl.class);

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskResponse createTask(Long familyId, Long userId, CreateTaskRequest request) {
        log.info("Creating task for family: {}", familyId);

        FamilyTask task = FamilyTask.builder()
                .familyId(familyId)
                .title(request.title())
                .description(request.description())
                .taskType(request.taskType())
                .status(TaskStatus.PENDING)
                .createdBy(userId)
                .assignedTo(request.assignedTo())
                .dueDate(request.dueDate())
                .priority(request.priority() != null ? request.priority() : 2)
                .notes(request.notes())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        FamilyTask savedTask = taskRepository.save(task);
        log.info("Task created with ID: {}", savedTask.getId());

        return toTaskResponse(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long taskId) {
        log.debug("Fetching task: {}", taskId);

        FamilyTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", String.valueOf(taskId)));

        return toTaskResponse(task);
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<TaskResponse> getFamilyTasks(Long familyId, int page, int size) {
        log.debug("Fetching tasks for family: {} (page: {}, size: {})", familyId, page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<FamilyTask> taskPage = taskRepository.findByFamilyIdAndStatus(
                familyId, TaskStatus.PENDING, pageable);

        return PaginationResponse.of(
                taskPage.stream().map(this::toTaskResponse).toList(),
                page, size, taskPage.getTotalElements()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<TaskResponse> getAssignedTasks(Long familyId, Long userId, int page, int size) {
        log.debug("Fetching assigned tasks for user: {} in family: {}", userId, familyId);

        List<FamilyTask> tasks = taskRepository.findAssignedActiveTasks(familyId, userId);
        int total = tasks.size();
        int start = Math.min(page * size, total);
        int end = Math.min(start + size, total);

        return PaginationResponse.of(
                tasks.subList(start, end).stream().map(this::toTaskResponse).toList(),
                page, size, total
        );
    }

    @Override
    public TaskResponse updateTask(Long taskId, Long userId, CreateTaskRequest request) {
        log.info("Updating task: {} by user: {}", taskId, userId);

        FamilyTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", String.valueOf(taskId)));

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setTaskType(request.taskType());
        task.setAssignedTo(request.assignedTo());
        task.setDueDate(request.dueDate());
        if (request.priority() != null) {
            task.setPriority(request.priority());
        }
        task.setNotes(request.notes());
        task.setUpdatedAt(LocalDateTime.now());

        taskRepository.save(task);
        log.info("Task updated: {}", taskId);

        return toTaskResponse(task);
    }

    @Override
    public TaskResponse completeTask(Long taskId, Long userId) {
        log.info("Completing task: {} by user: {}", taskId, userId);

        FamilyTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", String.valueOf(taskId)));

        task.markCompleted();
        taskRepository.save(task);
        log.info("Task completed: {}", taskId);

        return toTaskResponse(task);
    }

    @Override
    public void deleteTask(Long taskId, Long userId) {
        log.info("Deleting task: {} by user: {}", taskId, userId);

        FamilyTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", String.valueOf(taskId)));

        task.setStatus(TaskStatus.CANCELLED);
        task.setUpdatedAt(LocalDateTime.now());
        taskRepository.save(task);

        log.info("Task deleted: {}", taskId);
    }

    private TaskResponse toTaskResponse(FamilyTask task) {
        return new TaskResponse(
                task.getId(),
                task.getFamilyId(),
                task.getTitle(),
                task.getDescription(),
                task.getTaskType().getDisplayName(),
                task.getStatus().getDisplayName(),
                task.getCreatedBy(),
                task.getAssignedTo(),
                task.getDueDate(),
                task.getPriority(),
                task.getNotes(),
                task.getCreatedAt(),
                task.getUpdatedAt(),
                task.getCompletedAt()
        );
    }
}
