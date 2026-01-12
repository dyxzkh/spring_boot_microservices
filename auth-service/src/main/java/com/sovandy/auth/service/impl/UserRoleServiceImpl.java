package com.sovandy.auth.service.impl;
import com.sovandy.auth.mapper.UserRoleMapper;
import com.sovandy.auth.model.entity.UserRole;
import com.sovandy.auth.service.UserRoleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRoleMapper userRoleMapper;

    public UserRoleServiceImpl(UserRoleMapper userRoleMapper) {
        this.userRoleMapper = userRoleMapper;
    }

    @Override
    public UserRole getById(UUID id) {
        return userRoleMapper.getById(id);
    }

    @Override
    public List<UserRole> getRolesByUserId(UUID userId) {
        return userRoleMapper.getRolesByUserId(userId);
    }

    @Override
    public List<UserRole> getUsersByRoleId(UUID roleId) {
        return userRoleMapper.getUsersByRoleId(roleId);
    }

    @Override
    public void assignRole(UserRole userRole) {
        userRoleMapper.insert(userRole);
    }

    @Override
    public void removeRole(UUID id) {
        userRoleMapper.delete(id);
    }

    @Override
    public void removeRolesByUser(UUID userId) {
        userRoleMapper.deleteByUserId(userId);
    }

    @Override
    public void removeRolesByRole(UUID roleId) {
        userRoleMapper.deleteByRoleId(roleId);
    }
}
