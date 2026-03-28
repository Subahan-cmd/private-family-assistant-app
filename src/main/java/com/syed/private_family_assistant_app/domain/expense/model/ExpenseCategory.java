package com.syed.private_family_assistant_app.domain.expense.model;

public enum ExpenseCategory {
    FOOD("Food & Groceries"),
    UTILITIES("Utilities"),
    HEALTHCARE("Healthcare"),
    EDUCATION("Education"),
    ENTERTAINMENT("Entertainment"),
    TRANSPORTATION("Transportation"),
    HOUSING("Housing"),
    INSURANCE("Insurance"),
    SAVINGS("Savings"),
    OTHER("Other");

    private final String displayName;

    ExpenseCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

