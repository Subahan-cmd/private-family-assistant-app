package com.syed.private_family_assistant_app.domain.task.model;

public enum TaskType {
    GENERAL_TASK("General Task"),
    GROCERY("Grocery Item"),
    HOUSEHOLD("Household Chore"),
    APPOINTMENT("Appointment"),
    BILL_PAYMENT("Bill Payment");

    public final String displayName;

    TaskType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

