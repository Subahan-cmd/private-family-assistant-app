package com.syed.private_family_assistant_app.domain.task.repository;


import com.syed.private_family_assistant_app.domain.task.model.FamilyTask;
import com.syed.private_family_assistant_app.domain.task.model.TaskStatus;
import com.syed.private_family_assistant_app.domain.task.model.TaskType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository for Task entity.
 */
@Repository
public interface TaskRepository extends JpaRepository<FamilyTask, Long> {

    Page<FamilyTask> findByFamilyIdAndStatus(Long familyId, TaskStatus status, Pageable pageable);

    Page<FamilyTask> findByFamilyIdAndTaskType(Long familyId, TaskType taskType, Pageable pageable);

    @Query("SELECT t FROM FamilyTask t WHERE t.familyId = ?1 AND t.assignedTo = ?2 AND t.status != 'COMPLETED'")
    List<FamilyTask> findAssignedActiveTasks(Long familyId, Long userId);

    @Query("SELECT t FROM FamilyTask t WHERE t.familyId = ?1 AND t.dueDate BETWEEN ?2 AND ?3 AND t.status != 'CANCELLED'")
    List<FamilyTask> findTasksByDueDateRange(Long familyId, LocalDate startDate, LocalDate endDate);

    @Query("SELECT COUNT(t) FROM FamilyTask t WHERE t.familyId = ?1 AND t.status = 'PENDING'")
    long countPendingTasks(Long familyId);

    @Query("SELECT COUNT(t) FROM FamilyTask t WHERE t.familyId = ?1 AND t.taskType = 'GROCERY' AND t.status != 'COMPLETED'")
    long countPendingGroceryItems(Long familyId);
}
