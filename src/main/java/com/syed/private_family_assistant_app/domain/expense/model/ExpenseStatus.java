package com.syed.private_family_assistant_app.domain.expense.model;

public enum ExpenseStatus {
    ACTIVE("Active"),
    ARCHIVED("Archived"),
    DELETED("Deleted");

    private final String displayName;

    ExpenseStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

