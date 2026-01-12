package com.sovandy.auth.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    private UUID id;
    private String roleNameEn;
    private String roleNameKh;
    private String roleDescription;
    private OffsetDateTime createdAt;
    private UUID createdBy;
    private OffsetDateTime lastUpdatedAt;
    private UUID lastUpdatedBy;
    private Boolean isEnabled;
}

