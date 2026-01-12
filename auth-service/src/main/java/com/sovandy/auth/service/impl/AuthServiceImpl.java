package com.sovandy.auth.service.impl;

import com.sovandy.auth.exception.AuthenticationException;
import com.sovandy.auth.model.entity.User;
import com.sovandy.auth.security.JwtUtil;
import com.sovandy.auth.service.AuthService;
import com.sovandy.auth.service.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserService userService,
                           JwtUtil jwtUtil,
                           PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public String login(String username, String password) throws BadRequestException {

        // Fetch user or throw BadCredentialsException
        User user = userService.getByUsername(username)
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));

        // Check if user is enabled
        if (!user.getIsEnabled()) {
            throw new BadRequestException("Account is disabled");
        }

        // Verify password
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new BadRequestException("Invalid credentials");
        }

        // Return JWT token
        return jwtUtil.generateToken(user.getId());
    }

    @Override
    @Transactional
    public String register(String username, String password) {

        // Check duplicates
        if (userService.existsByUsername(username)) {
            throw new AuthenticationException("Username already exists");
        }

        // Create new user
        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setIsEnabled(true);

        User savedUser = userService.save(user);

        // Return JWT token
        return jwtUtil.generateToken(savedUser.getId());
    }
}
