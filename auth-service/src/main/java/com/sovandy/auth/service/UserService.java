package com.sovandy.auth.service;

import com.sovandy.auth.model.entity.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    User getById(UUID id);
    List<User> getAll();
    void create(User user);
    void update(User user);
    void delete(UUID id);
    Optional<User> getByUsername(String username);
    boolean existsByUsername(String username);
    User save(User user);
    boolean updateFCMToken(String token, UUID userId);
}