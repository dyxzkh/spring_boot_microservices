package com.school.sovandy.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@RestControllerAdvice
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class GlobalExceptionHandler {

    private final RequestLoggingService loggingService;
    private final MessageSourceService messageSourceService;
    private final ApplicationContext applicationContext;

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NoHandlerFoundException ex, HttpServletRequest request) {
        String message = resolveMessage("error.notFound", "Resource not found");
        return buildResponseEntity(HttpStatus.NOT_FOUND, message, request, ex, null);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleResponseStatus(ResponseStatusException ex, HttpServletRequest request) {
        HttpStatus status = (ex.getStatusCode() instanceof HttpStatus s)
                ? s
                : HttpStatus.valueOf(ex.getStatusCode().value());

        String message = ex.getReason() != null
                ? ex.getReason()
                : resolveMessage("error.status." + status.value(), status.getReasonPhrase());

        return buildResponseEntity(status, message, request, ex, null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<ValidationError> validationErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::mapToValidationError)
                .collect(Collectors.toList());

        String message = resolveMessage("error.validation", "Validation failed");
        return buildResponseEntity(HttpStatus.BAD_REQUEST, message, request, ex, validationErrors);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        String message = resolveMessage("error.typeMismatch",
                String.format("Parameter '%s' must be of type %s",
                        ex.getName(),
                        ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown"));
        return buildResponseEntity(HttpStatus.BAD_REQUEST, message, request, ex, null);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParameter(MissingServletRequestParameterException ex, HttpServletRequest request) {
        String message = resolveMessage("error.missingParameter",
                String.format("Required parameter '%s' is missing", ex.getParameterName()));
        return buildResponseEntity(HttpStatus.BAD_REQUEST, message, request, ex, null);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex, HttpServletRequest request) {
        HttpStatus status = ex.getStatus() != null ? ex.getStatus() : HttpStatus.BAD_REQUEST;
        String message = resolveMessage(ex.getMessageKey(), ex.getMessage());
        return buildResponseEntity(status, message, request, ex, ex.getErrors());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, HttpServletRequest request) {
        log.error("Unhandled exception occurred", ex);
        String message = resolveMessage("error.internal", "Internal server error");
        return buildResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR, message, request, ex, null);
    }

    private ResponseEntity<ErrorResponse> buildResponseEntity(
            HttpStatus status, String message, HttpServletRequest request,
            Exception ex, List<ValidationError> validationErrors) {

        // Log exception
        this.loggingService.logError(request, status, ex);

        String errorId = UUID.randomUUID().toString();

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .path(request.getRequestURI())
                .method(request.getMethod())
                .errorId(errorId)
                .correlationId(request.getHeader("X-Correlation-ID"))
                .validationErrors(validationErrors)
                .build();

        if (isDevProfile()) {
            errorResponse.setDebugMessage(ex.getMessage());
            errorResponse.setStackTrace(Arrays.stream(ex.getStackTrace())
                    .limit(10)
                    .map(StackTraceElement::toString)
                    .collect(Collectors.joining("\n")));
        }

        return ResponseEntity.status(status)
                .header("X-Error-ID", errorId)
                .body(errorResponse);
    }

    private ValidationError mapToValidationError(FieldError fieldError) {
        return ValidationError.builder()
                .field(fieldError.getField())
                .rejectedValue(fieldError.getRejectedValue())
                .message(resolveMessage("validation." + fieldError.getCode(), fieldError.getDefaultMessage()))
                .build();
    }

    private String resolveMessage(String key, String defaultMsg) {
        try {
            return messageSourceService.getMessage(key, LocaleContextHolder.getLocale());
        } catch (Exception e) {
            return defaultMsg;
        }
    }

    private boolean isDevProfile() {
        return applicationContext != null &&
                Arrays.asList(applicationContext.getEnvironment().getActiveProfiles())
                        .contains("dev");
    }
}
