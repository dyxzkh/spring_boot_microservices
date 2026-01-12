package com.sovandy.auth.mapper;

import com.sovandy.auth.model.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.UUID;

@Mapper
public interface RoleMapper {

    Role getById(@Param("id") UUID id);

    List<Role> getAll();

    void insert(Role role);

    void update(Role role);

    void delete(@Param("id") UUID id);
}