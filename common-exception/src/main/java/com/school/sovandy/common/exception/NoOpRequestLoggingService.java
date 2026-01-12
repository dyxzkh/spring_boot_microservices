package com.school.sovandy.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnMissingBean(RequestLoggingService.class)
public class NoOpRequestLoggingService implements RequestLoggingService {
    @Override
    public void logError(HttpServletRequest request, HttpStatus status, Exception ex) {
        // No-op default implementation
    }
}
