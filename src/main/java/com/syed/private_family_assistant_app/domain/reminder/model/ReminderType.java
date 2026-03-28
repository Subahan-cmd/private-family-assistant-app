package com.syed.private_family_assistant_app.domain.reminder.model;

public enum ReminderType {
    APPOINTMENT("Appointment"),
    MEDICATION("Medication"),
    BILL_DUE("Bill Due"),
    TASK("Task"),
    BIRTHDAY("Birthday"),
    ANNIVERSARY("Anniversary"),
    DOCUMENT_EXPIRY("Document Expiry"),
    HEALTH_CHECKUP("Health Checkup"),
    OTHER("Other");

    public final String displayName;

    ReminderType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

