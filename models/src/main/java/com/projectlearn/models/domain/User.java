package com.projectlearn.models.domain;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;
    private String passwordHash;
    private String fullName;
    private boolean isActive;
}