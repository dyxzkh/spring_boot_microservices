package com.sovandy.auth.service.impl;

import com.sovandy.auth.mapper.UserMapper;
import com.sovandy.auth.model.entity.User;
import com.sovandy.auth.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User getById(UUID id) {
        return userMapper.getById(id);
    }

    @Override
    public List<User> getAll() {
        return userMapper.getAll();
    }

    @Override
    public void create(User user) {
        userMapper.insert(user);
    }

    @Override
    public void update(User user) {
        userMapper.update(user);
    }

    @Override
    public void delete(UUID id) {
        userMapper.delete(id);
    }

    @Override
    public Optional<User> getByUsername(String username) {
        // MyBatis query needed for this
        return userMapper.getAll()
                .stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
    }

    @Override
    public boolean existsByUsername(String username) {
        return userMapper.existsByUsername(username);
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(UUID.randomUUID());
        }
        userMapper.insert(user);
        return user;
    }

    @Override
    public boolean updateFCMToken(String token, UUID id) {
        if (token == null) {
            throw new IllegalArgumentException("token is null");
        }
        return userMapper.updateFCMToken(token, id);
    }
}
