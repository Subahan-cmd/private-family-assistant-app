package com.syed.private_family_assistant_app.domain.auth.model;

/**
 * Enum for granular permissions in the application.
 * Follows the principle of least privilege for fine-grained access control.
 */
public enum Permission {
    // User Management
    USER_CREATE("user:create"),
    USER_READ("user:read"),
    USER_UPDATE("user:update"),
    USER_DELETE("user:delete"),

    // Family Management
    FAMILY_CREATE("family:create"),
    FAMILY_READ("family:read"),
    FAMILY_UPDATE("family:update"),
    FAMILY_DELETE("family:delete"),

    // Expense Management
    EXPENSE_CREATE("expense:create"),
    EXPENSE_READ("expense:read"),
    EXPENSE_UPDATE("expense:update"),
    EXPENSE_DELETE("expense:delete"),

    // Task Management
    TASK_CREATE("task:create"),
    TASK_READ("task:read"),
    TASK_UPDATE("task:update"),
    TASK_DELETE("task:delete"),

    // Health Tracking
    HEALTH_CREATE("health:create"),
    HEALTH_READ("health:read"),
    HEALTH_UPDATE("health:update"),
    HEALTH_DELETE("health:delete"),

    // Document Management
    DOCUMENT_CREATE("document:create"),
    DOCUMENT_READ("document:read"),
    DOCUMENT_UPDATE("document:update"),
    DOCUMENT_DELETE("document:delete"),

    // Reminder & Notification
    REMINDER_CREATE("reminder:create"),
    REMINDER_READ("reminder:read"),
    REMINDER_UPDATE("reminder:update"),
    REMINDER_DELETE("reminder:delete");

    private final String code;

    Permission(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}

