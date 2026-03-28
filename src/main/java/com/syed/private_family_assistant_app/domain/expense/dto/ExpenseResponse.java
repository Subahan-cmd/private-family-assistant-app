package com.syed.private_family_assistant_app.domain.expense.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO for expense responses.
 */
public record ExpenseResponse(
        Long id,
        Long familyId,
        String description,
        BigDecimal amount,
        String category,
        LocalDate expenseDate,
        Long createdBy,
        String status,
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

