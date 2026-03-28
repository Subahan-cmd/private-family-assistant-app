package com.syed.private_family_assistant_app.domain.expense.dto;

import com.syed.private_family_assistant_app.domain.expense.model.ExpenseCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO for expense creation/update requests.
 */
public record CreateExpenseRequest(
        @NotBlank(message = "Description is required")
        @Size(min = 3, max = 255, message = "Description must be between 3 and 255 characters")
        String description,

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
        @DecimalMax(value = "999999.99", message = "Amount cannot exceed 999999.99")
        BigDecimal amount,

        @NotNull(message = "Category is required") ExpenseCategory category,

        @NotNull(message = "Expense date is required")
        @PastOrPresent(message = "Expense date cannot be in the future")
        LocalDate expenseDate,

        @Size(max = 500, message = "Notes must not exceed 500 characters")
        String notes
) {}
