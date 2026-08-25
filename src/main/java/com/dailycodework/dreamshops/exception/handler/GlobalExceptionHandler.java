package com.dailycodework.dreamshops.exception.handler;

import com.dailycodework.dreamshops.exception.ResourceAlreadyExistsException;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.exception.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFoundException(HttpServletRequest http, ResourceNotFoundException e) {
        var response = new ErrorResponse("Resource not found!", HttpStatus.NOT_FOUND.value(),
                e.getMessage(), http.getRequestURI(), Instant.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> resourceAlreadyExistsException(HttpServletRequest http, ResourceAlreadyExistsException e) {
        var response = new ErrorResponse("Resource already exists!", HttpStatus.CONFLICT.value(),
                e.getMessage(), http.getRequestURI(), Instant.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

    }

}
