package com.school.sovandy.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
public class BusinessException extends RuntimeException {
    private final String messageKey;
    private final HttpStatus status;
    private final List<ValidationError> errors;

    public BusinessException(String messageKey, String message, HttpStatus status) {
        super(message);
        this.messageKey = messageKey;
        this.status = status;
        this.errors = null;
    }

    public BusinessException(String messageKey, String message, HttpStatus status, List<ValidationError> errors) {
        super(message);
        this.messageKey = messageKey;
        this.status = status;
        this.errors = errors;
    }
}
