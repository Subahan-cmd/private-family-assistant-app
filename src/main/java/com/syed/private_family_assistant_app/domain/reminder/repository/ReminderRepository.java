package com.syed.private_family_assistant_app.domain.reminder.repository;

import com.syed.private_family_assistant_app.domain.reminder.model.Reminder;
import com.syed.private_family_assistant_app.domain.reminder.model.ReminderStatus;
import com.syed.private_family_assistant_app.domain.reminder.model.ReminderType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for Reminder entity.
 */
@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    Page<Reminder> findByFamilyIdAndStatus(Long familyId, ReminderStatus status, Pageable pageable);

    @Query("SELECT r FROM Reminder r WHERE r.familyId = ?1 AND r.reminderTime <= ?2 AND r.status = 'PENDING'")
    List<Reminder> findDueReminders(Long familyId, LocalDateTime now);

    @Query("SELECT r FROM Reminder r WHERE r.assignedTo = ?1 AND r.status = 'PENDING'")
    Page<Reminder> findAssignedReminders(Long userId, Pageable pageable);

    @Query("SELECT r FROM Reminder r WHERE r.familyId = ?1 AND r.reminderType = ?2 AND r.status != 'CANCELLED'")
    List<Reminder> findByFamilyAndType(Long familyId, ReminderType type);
}
