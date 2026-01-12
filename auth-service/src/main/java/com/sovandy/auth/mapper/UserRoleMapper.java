package com.sovandy.auth.mapper;

import com.sovandy.auth.model.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.UUID;

@Mapper
public interface UserRoleMapper {

    UserRole getById(@Param("id") UUID id);

    List<UserRole> getRolesByUserId(@Param("userId") UUID userId);

    List<UserRole> getUsersByRoleId(@Param("roleId") UUID roleId);

    void insert(UserRole userRole);

    void delete(@Param("id") UUID id);

    void deleteByUserId(@Param("userId") UUID userId);

    void deleteByRoleId(@Param("roleId") UUID roleId);

    boolean existsByUsername(@Param("username") String username);
}
