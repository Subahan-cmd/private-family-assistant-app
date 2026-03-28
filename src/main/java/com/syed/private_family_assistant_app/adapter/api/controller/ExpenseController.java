package com.syed.private_family_assistant_app.adapter.api.controller;

import com.syed.private_family_assistant_app.application.expense.service.ExpenseService;
import com.syed.private_family_assistant_app.common.dto.ApiResponse;
import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.domain.expense.dto.CreateExpenseRequest;
import com.syed.private_family_assistant_app.domain.expense.dto.ExpenseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for expense management endpoints.
 */
@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
@Tag(name = "Expense Management", description = "Family expense tracking and analysis")
@SecurityRequirement(name = "bearer-jwt")
public class ExpenseController {

    private final ExpenseService expenseService;

    /**
     * Create a new expense.
     */
    @PostMapping
    @Operation(summary = "Create expense", description = "Record a new family expense")
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(
            @RequestParam Long familyId,
            @Valid @RequestBody CreateExpenseRequest request,
            Authentication authentication) {
        ExpenseResponse response = expenseService.createExpense(familyId, 1L, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Expense created successfully", response));
    }

    /**
     * Get expense by ID.
     */
    @GetMapping("/{expenseId}")
    @Operation(summary = "Get expense", description = "Retrieve expense details")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseById(@PathVariable Long expenseId) {
        ExpenseResponse response = expenseService.getExpenseById(expenseId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get family expenses with pagination.
     */
    @GetMapping
    @Operation(summary = "List expenses", description = "Get family expenses with pagination")
    public ResponseEntity<ApiResponse<PaginationResponse<ExpenseResponse>>> getFamilyExpenses(
            @RequestParam Long familyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PaginationResponse<ExpenseResponse> response = expenseService.getFamilyExpenses(familyId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Update expense.
     */
    @PutMapping("/{expenseId}")
    @Operation(summary = "Update expense", description = "Update expense details")
    public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(
            @PathVariable Long expenseId,
            @Valid @RequestBody CreateExpenseRequest request,
            Authentication authentication) {
        ExpenseResponse response = expenseService.updateExpense(expenseId, 1L, request);
        return ResponseEntity.ok(ApiResponse.success("Expense updated successfully", response));
    }

    /**
     * Delete expense.
     */
    @DeleteMapping("/{expenseId}")
    @Operation(summary = "Delete expense", description = "Delete an expense")
    public ResponseEntity<ApiResponse<?>> deleteExpense(
            @PathVariable Long expenseId,
            Authentication authentication) {
        expenseService.deleteExpense(expenseId, 1L);
        return ResponseEntity.ok(ApiResponse.success("Expense deleted successfully", null));
    }
}

