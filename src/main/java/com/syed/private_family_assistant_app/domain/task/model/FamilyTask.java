package com.syed.private_family_assistant_app.domain.task.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks", indexes = {
        @Index(name = "idx_family_id", columnList = "family_id"),
        @Index(name = "idx_assigned_to", columnList = "assigned_to"),
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_task_type", columnList = "task_type")
})
@Schema(hidden = true)
public class FamilyTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long familyId;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskType taskType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.PENDING;

    @Column(nullable = false)
    private Long createdBy;

    private Long assignedTo;
    private LocalDate dueDate;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    private LocalDateTime completedAt;

    @Column(length = 500)
    private String notes;

    private Integer priority = 2;

    public FamilyTask() {}

    // Getters
    public Long getId() { return id; }
    public Long getFamilyId() { return familyId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskType getTaskType() { return taskType; }
    public TaskStatus getStatus() { return status; }
    public Long getCreatedBy() { return createdBy; }
    public Long getAssignedTo() { return assignedTo; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getNotes() { return notes; }
    public Integer getPriority() { return priority; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setFamilyId(Long familyId) { this.familyId = familyId; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setTaskType(TaskType taskType) { this.taskType = taskType; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }
    public void setAssignedTo(Long assignedTo) { this.assignedTo = assignedTo; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public void markCompleted() {
        this.status = TaskStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void markInProgress() {
        this.status = TaskStatus.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now();
    }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final FamilyTask task = new FamilyTask();
        public Builder familyId(Long v) { task.familyId = v; return this; }
        public Builder title(String v) { task.title = v; return this; }
        public Builder description(String v) { task.description = v; return this; }
        public Builder taskType(TaskType v) { task.taskType = v; return this; }
        public Builder status(TaskStatus v) { task.status = v; return this; }
        public Builder createdBy(Long v) { task.createdBy = v; return this; }
        public Builder assignedTo(Long v) { task.assignedTo = v; return this; }
        public Builder dueDate(LocalDate v) { task.dueDate = v; return this; }
        public Builder notes(String v) { task.notes = v; return this; }
        public Builder priority(Integer v) { task.priority = v; return this; }
        public Builder createdAt(LocalDateTime v) { task.createdAt = v; return this; }
        public Builder updatedAt(LocalDateTime v) { task.updatedAt = v; return this; }
        public FamilyTask build() { return task; }
    }
}
