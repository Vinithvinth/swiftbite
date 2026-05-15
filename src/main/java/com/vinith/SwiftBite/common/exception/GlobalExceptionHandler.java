package com.vinith.SwiftBite.common.exception;

import java.time.LocalDateTime;

import javax.management.relation.RelationNotFoundException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import io.micrometer.core.instrument.config.validate.ValidationException;

public class GlobalExceptionHandler {

    public record ErrorResponse(
    int status,
    String message,
    String path,
    LocalDateTime timestamp
) {}

    @ExceptionHandler(RelationNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound() {}

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidation() {}

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral() {}
}
