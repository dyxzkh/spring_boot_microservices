package com.sovandy.auth.service;

import org.apache.coyote.BadRequestException;

public interface AuthService {
    String login(String username, String password) throws BadRequestException;
    String register(String username, String password);

}
