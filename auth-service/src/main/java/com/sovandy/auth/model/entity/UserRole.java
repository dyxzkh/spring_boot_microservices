package com.sovandy.auth.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRole {
    private UUID id;
    private UUID userId;
    private UUID roleId;
    private OffsetDateTime createdAt;
    private UUID createdBy;
    private OffsetDateTime lastUpdatedAt;
    private UUID lastUpdatedBy;
    private Boolean isEnabled;

}
