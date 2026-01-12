package com.school.sovandy.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public interface RequestLoggingService {
    void logError(HttpServletRequest request, HttpStatus status, Exception ex);
}
