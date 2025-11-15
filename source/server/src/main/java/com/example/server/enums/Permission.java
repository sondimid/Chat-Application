package com.example.server.enums;

import lombok.Getter;

@Getter
public enum Permission {
    USER_CREATE("Create User"),
    USER_UPDATE("Update User"),
    USER_VIEW("View User"),
    USER_DELETE("Delete User"),
    USER_LOCK("Lock User"),
    ROLE_VIEW("View Role"),
    USER_REMOVE("Remove User"),
    USER_APPROVE("Approve User"),
    USER_REJECT("Reject User"),
    ROLE_CREATE("Create Role"),
    ROLE_UPDATE("Update Role"),
    ROLE_DELETE("Delete Role"),
    ROLE_ASSIGN("Assign role to user"),
    PERMISSION_CREATE("Create Permission"),
    PERMISSION_UPDATE("Update Permission"),
    PERMISSION_DELETE("Delete Permission"),
    PERMISSION_VIEW("View Permission"),
    ;

    private final String description;
    Permission(String s) {
        this.description = s;
    }
}
