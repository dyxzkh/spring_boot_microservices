package com.sovandy.auth.service;

import com.sovandy.auth.model.entity.UserRole;

import java.util.List;
import java.util.UUID;

public interface UserRoleService {
    UserRole getById(UUID id);
    List<UserRole> getRolesByUserId(UUID userId);
    List<UserRole> getUsersByRoleId(UUID roleId);
    void assignRole(UserRole userRole);
    void removeRole(UUID id);
    void removeRolesByUser(UUID userId);
    void removeRolesByRole(UUID roleId);
}