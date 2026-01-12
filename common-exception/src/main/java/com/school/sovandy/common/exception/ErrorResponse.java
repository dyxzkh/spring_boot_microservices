package com.school.sovandy.common.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private String method;
    private String errorId;
    private String correlationId;
    private String debugMessage;
    private String stackTrace;
    private List<ValidationError> validationErrors;
}
