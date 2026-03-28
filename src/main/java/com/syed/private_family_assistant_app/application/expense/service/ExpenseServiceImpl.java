package com.syed.private_family_assistant_app.application.expense.service;

import com.syed.private_family_assistant_app.common.dto.PaginationResponse;
import com.syed.private_family_assistant_app.common.exception.ResourceNotFoundException;
import com.syed.private_family_assistant_app.domain.expense.dto.CreateExpenseRequest;
import com.syed.private_family_assistant_app.domain.expense.dto.ExpenseResponse;
import com.syed.private_family_assistant_app.domain.expense.model.Expense;
import com.syed.private_family_assistant_app.domain.expense.model.ExpenseStatus;
import com.syed.private_family_assistant_app.domain.expense.repository.ExpenseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Expense service implementation for managing family expenses.
 */
@Service
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private static final Logger log = LoggerFactory.getLogger(ExpenseServiceImpl.class);

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public ExpenseResponse createExpense(Long familyId, Long userId, CreateExpenseRequest request) {
        log.info("Creating expense for family: {}", familyId);

        Expense expense = Expense.builder()
                .familyId(familyId)
                .description(request.description())
                .amount(request.amount())
                .category(request.category())
                .expenseDate(request.expenseDate())
                .createdBy(userId)
                .status(ExpenseStatus.ACTIVE)
                .notes(request.notes())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Expense saved = expenseRepository.save(expense);
        log.info("Expense created with ID: {}", saved.getId());

        return toExpenseResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ExpenseResponse getExpenseById(Long expenseId) {
        log.debug("Fetching expense: {}", expenseId);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", String.valueOf(expenseId)));

        return toExpenseResponse(expense);
    }

    @Override
    @Transactional(readOnly = true)
    public PaginationResponse<ExpenseResponse> getFamilyExpenses(Long familyId, int page, int size) {
        log.debug("Fetching expenses for family: {} (page: {}, size: {})", familyId, page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<Expense> expensePage = expenseRepository.findByFamilyIdAndStatus(
                familyId, ExpenseStatus.ACTIVE, pageable);

        return PaginationResponse.of(
                expensePage.stream().map(this::toExpenseResponse).toList(),
                page, size, expensePage.getTotalElements());
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getTotalFamilyExpenses(Long familyId) {
        log.debug("Calculating total expenses for family: {}", familyId);
        return expenseRepository.getTotalFamilyExpenses(familyId);
    }

    @Override
    public ExpenseResponse updateExpense(Long expenseId, Long userId, CreateExpenseRequest request) {
        log.info("Updating expense: {} by user: {}", expenseId, userId);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", String.valueOf(expenseId)));

        expense.setDescription(request.description());
        expense.setAmount(request.amount());
        expense.setCategory(request.category());
        expense.setExpenseDate(request.expenseDate());
        expense.setNotes(request.notes());
        expense.setUpdatedAt(LocalDateTime.now());

        expenseRepository.save(expense);
        log.info("Expense updated: {}", expenseId);

        return toExpenseResponse(expense);
    }

    @Override
    public void deleteExpense(Long expenseId, Long userId) {
        log.info("Deleting expense: {} by user: {}", expenseId, userId);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", String.valueOf(expenseId)));

        expense.setStatus(ExpenseStatus.DELETED);
        expense.setUpdatedAt(LocalDateTime.now());
        expenseRepository.save(expense);

        log.info("Expense deleted: {}", expenseId);
    }

    private ExpenseResponse toExpenseResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getFamilyId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory().getDisplayName(),
                expense.getExpenseDate(),
                expense.getCreatedBy(),
                expense.getStatus().getDisplayName(),
                expense.getNotes(),
                expense.getCreatedAt(),
                expense.getUpdatedAt());
    }
}

