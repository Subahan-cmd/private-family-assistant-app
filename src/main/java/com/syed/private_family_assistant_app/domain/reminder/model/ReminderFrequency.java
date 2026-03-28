package com.syed.private_family_assistant_app.domain.reminder.model;

public enum ReminderFrequency {
    ONCE("Once"),
    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly"),
    YEARLY("Yearly");

	public final String displayName;

    ReminderFrequency(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

