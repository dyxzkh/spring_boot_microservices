package com.sovandy.auth.service.impl;

import com.sovandy.auth.mapper.RoleMapper;
import com.sovandy.auth.model.entity.Role;
import com.sovandy.auth.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleMapper roleMapper;

    public RoleServiceImpl(RoleMapper roleMapper) {
        this.roleMapper = roleMapper;
    }

    @Override
    public Role getById(UUID id) {
        return roleMapper.getById(id);
    }

    @Override
    public List<Role> getAll() {
        return roleMapper.getAll();
    }

    @Override
    public void create(Role role) {
        roleMapper.insert(role);
    }

    @Override
    public void update(Role role) {
        roleMapper.update(role);
    }

    @Override
    public void delete(UUID id) {
        roleMapper.delete(id);
    }
}