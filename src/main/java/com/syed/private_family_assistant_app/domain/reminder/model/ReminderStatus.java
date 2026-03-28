package com.syed.private_family_assistant_app.domain.reminder.model;

public enum ReminderStatus {
    PENDING("Pending"),
    SENT("Sent"),
    SNOOZED("Snoozed"),
    CANCELLED("Cancelled");

    public final String displayName;

    ReminderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

