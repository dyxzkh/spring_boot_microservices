package com.school.sovandy.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RequestLoggingServiceImpl implements RequestLoggingService {

    @Override
    public void logError(HttpServletRequest request, HttpStatus status, Exception ex) {
        // Example logging
        log.error("Request [{} {}] failed with status {}: {}",
                request.getMethod(), request.getRequestURI(), status.value(), ex.getMessage());
    }
}
