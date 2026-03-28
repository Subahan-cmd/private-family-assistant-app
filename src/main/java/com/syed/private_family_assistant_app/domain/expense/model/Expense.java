package com.syed.private_family_assistant_app.domain.expense.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses", indexes = {
        @Index(name = "idx_family_id", columnList = "family_id"),
        @Index(name = "idx_user_id", columnList = "created_by"),
        @Index(name = "idx_expense_date", columnList = "expense_date"),
        @Index(name = "idx_category", columnList = "category")
})
@Schema(hidden = true)
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long familyId;

    @Column(nullable = false, length = 255)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExpenseCategory category;

    @Column(nullable = false)
    private LocalDate expenseDate;

    @Column(nullable = false)
    private Long createdBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExpenseStatus status = ExpenseStatus.ACTIVE;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    @Column(length = 500)
    private String notes;

    public Expense() {}

    // Getters
    public Long getId() { return id; }
    public Long getFamilyId() { return familyId; }
    public String getDescription() { return description; }
    public BigDecimal getAmount() { return amount; }
    public ExpenseCategory getCategory() { return category; }
    public LocalDate getExpenseDate() { return expenseDate; }
    public Long getCreatedBy() { return createdBy; }
    public ExpenseStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public String getNotes() { return notes; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setFamilyId(Long familyId) { this.familyId = familyId; }
    public void setDescription(String description) { this.description = description; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setCategory(ExpenseCategory category) { this.category = category; }
    public void setExpenseDate(LocalDate expenseDate) { this.expenseDate = expenseDate; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }
    public void setStatus(ExpenseStatus status) { this.status = status; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setNotes(String notes) { this.notes = notes; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Expense expense = new Expense();
        public Builder familyId(Long v) { expense.familyId = v; return this; }
        public Builder description(String v) { expense.description = v; return this; }
        public Builder amount(BigDecimal v) { expense.amount = v; return this; }
        public Builder category(ExpenseCategory v) { expense.category = v; return this; }
        public Builder expenseDate(LocalDate v) { expense.expenseDate = v; return this; }
        public Builder createdBy(Long v) { expense.createdBy = v; return this; }
        public Builder status(ExpenseStatus v) { expense.status = v; return this; }
        public Builder notes(String v) { expense.notes = v; return this; }
        public Builder createdAt(LocalDateTime v) { expense.createdAt = v; return this; }
        public Builder updatedAt(LocalDateTime v) { expense.updatedAt = v; return this; }
        public Expense build() { return expense; }
    }
}
