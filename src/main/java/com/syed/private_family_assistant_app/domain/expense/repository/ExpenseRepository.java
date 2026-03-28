package com.syed.private_family_assistant_app.domain.expense.repository;

import com.syed.private_family_assistant_app.domain.expense.model.Expense;
import com.syed.private_family_assistant_app.domain.expense.model.ExpenseCategory;
import com.syed.private_family_assistant_app.domain.expense.model.ExpenseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Repository for Expense entity.
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    Page<Expense> findByFamilyIdAndStatus(Long familyId, ExpenseStatus status, Pageable pageable);

    @Query("SELECT e FROM Expense e WHERE e.familyId = ?1 AND e.expenseDate BETWEEN ?2 AND ?3 AND e.status = 'ACTIVE'")
    List<Expense> findFamilyExpensesByDateRange(Long familyId, LocalDate startDate, LocalDate endDate);

    @Query("SELECT e FROM Expense e WHERE e.familyId = ?1 AND e.category = ?2 AND e.status = 'ACTIVE'")
    List<Expense> findByFamilyAndCategory(Long familyId, ExpenseCategory category);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.familyId = ?1 AND e.status = 'ACTIVE'")
    BigDecimal getTotalFamilyExpenses(Long familyId);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.familyId = ?1 AND e.category = ?2 AND e.status = 'ACTIVE'")
    BigDecimal getTotalCategoryExpenses(Long familyId, ExpenseCategory category);
}
