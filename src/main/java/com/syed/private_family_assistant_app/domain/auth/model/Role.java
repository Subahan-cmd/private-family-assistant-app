package com.syed.private_family_assistant_app.domain.auth.model;

import java.util.Set;

/**
 * Enum for application roles - using sealed class pattern for type safety.
 */
public enum Role {
    ADMIN("ROLE_ADMIN", "Administrator", Set.of(
            Permission.USER_CREATE, Permission.USER_READ, Permission.USER_UPDATE, Permission.USER_DELETE,
            Permission.FAMILY_CREATE, Permission.FAMILY_READ, Permission.FAMILY_UPDATE, Permission.FAMILY_DELETE,
            Permission.EXPENSE_CREATE, Permission.EXPENSE_READ, Permission.EXPENSE_UPDATE, Permission.EXPENSE_DELETE,
            Permission.TASK_CREATE, Permission.TASK_READ, Permission.TASK_UPDATE, Permission.TASK_DELETE,
            Permission.HEALTH_CREATE, Permission.HEALTH_READ, Permission.HEALTH_UPDATE, Permission.HEALTH_DELETE,
            Permission.DOCUMENT_CREATE, Permission.DOCUMENT_READ, Permission.DOCUMENT_UPDATE, Permission.DOCUMENT_DELETE,
            Permission.REMINDER_CREATE, Permission.REMINDER_READ, Permission.REMINDER_UPDATE, Permission.REMINDER_DELETE
    )),

    FAMILY_OWNER("ROLE_FAMILY_OWNER", "Family Owner", Set.of(
            Permission.USER_READ, Permission.USER_UPDATE,
            Permission.FAMILY_READ, Permission.FAMILY_UPDATE,
            Permission.EXPENSE_CREATE, Permission.EXPENSE_READ, Permission.EXPENSE_UPDATE, Permission.EXPENSE_DELETE,
            Permission.TASK_CREATE, Permission.TASK_READ, Permission.TASK_UPDATE, Permission.TASK_DELETE,
            Permission.HEALTH_READ, Permission.HEALTH_UPDATE,
            Permission.DOCUMENT_CREATE, Permission.DOCUMENT_READ, Permission.DOCUMENT_UPDATE, Permission.DOCUMENT_DELETE,
            Permission.REMINDER_CREATE, Permission.REMINDER_READ, Permission.REMINDER_UPDATE, Permission.REMINDER_DELETE
    )),

    FAMILY_MEMBER("ROLE_FAMILY_MEMBER", "Family Member", Set.of(
            Permission.USER_READ, Permission.USER_UPDATE,
            Permission.FAMILY_READ,
            Permission.EXPENSE_CREATE, Permission.EXPENSE_READ,
            Permission.TASK_CREATE, Permission.TASK_READ, Permission.TASK_UPDATE,
            Permission.HEALTH_CREATE, Permission.HEALTH_READ,
            Permission.DOCUMENT_READ,
            Permission.REMINDER_READ
    )),

    GUEST("ROLE_GUEST", "Guest", Set.of(
            Permission.USER_READ,
            Permission.FAMILY_READ,
            Permission.DOCUMENT_READ
    ));

    private final String authority;
    private final String description;
    private final Set<Permission> permissions;

    Role(String authority, String description, Set<Permission> permissions) {
        this.authority = authority;
        this.description = description;
        this.permissions = permissions;
    }

    public String getAuthority() {
        return authority;
    }

    public String getDescription() {
        return description;
    }

    public Set<Permission> getPermissions() {
        return Set.copyOf(permissions);
    }

    public boolean hasPermission(Permission permission) {
        return permissions.contains(permission);
    }
}

