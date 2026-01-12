package com.sovandy.auth.service;

import com.sovandy.auth.model.entity.Role;

import java.util.List;
import java.util.UUID;

public interface RoleService {
    Role getById(UUID id);
    List<Role> getAll();
    void create(Role role);
    void update(Role role);
    void delete(UUID id);
}
