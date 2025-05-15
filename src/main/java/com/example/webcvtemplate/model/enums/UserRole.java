package com.example.webcvtemplate.model.enums;

import lombok.Getter;

@Getter
public enum UserRole {
    ADMIN("ROLE_ADMIN"),
    SALE("ROLE_SALE");


    private final String value;

    UserRole(String value) {
        this.value = value;
    }
}
