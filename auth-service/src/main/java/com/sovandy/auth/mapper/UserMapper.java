package com.sovandy.auth.mapper;

import com.sovandy.auth.model.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Mapper
public interface UserMapper {
    User getById(@Param("id") UUID id);

    List<User> getAll();

    void insert(User user);

    void update(User user);

    void delete(@Param("id") UUID id);

    Optional<User> findByUsername(String username);

    User getByUsername(String username);

    //boolean existsByUsername(String username);

    boolean existsByUsername(@Param("username") String username);

    boolean updateFCMToken(@Param("token") String token, @Param("userId") UUID userId);
}

