package com.sovandy.auth.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private UUID id;
    private String username;
    private String passwordHash;
    private OffsetDateTime lastLoginAt;
    private Integer failedLoginAttempts;
    private OffsetDateTime accountLockedUntil;
    private OffsetDateTime createdAt;
    private UUID createdBy;
    private OffsetDateTime lastUpdatedAt;
    private UUID lastUpdatedBy;
    private Boolean isEnabled;
}

