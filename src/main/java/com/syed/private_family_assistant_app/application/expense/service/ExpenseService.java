package com.syed.private_family_assistant_app.application.expense.service;

import java.math.BigDecimal;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.expense.dto.CreateExpenseRequest;
import com.syed.private_family_assistant_app.domain.expense.dto.ExpenseResponse;

/**
 * Service interface for expense management operations.
 */
public interface ExpenseService {

    /**
     * Create a new expense.
     */
    ExpenseResponse createExpense(Long familyId, Long userId, CreateExpenseRequest request);

    /**
     * Get expense by ID.
     */
    ExpenseResponse getExpenseById(Long expenseId);

    /**
     * Get family expenses with pagination.
     */
    PaginationResponse<ExpenseResponse> getFamilyExpenses(Long familyId, int page, int size);

    /**
     * Get total family expenses.
     */
    BigDecimal getTotalFamilyExpenses(Long familyId);

    /**
     * Update expense.
     */
    ExpenseResponse updateExpense(Long expenseId, Long userId, CreateExpenseRequest request);

    /**
     * Delete expense.
     */
    void deleteExpense(Long expenseId, Long userId);
}

