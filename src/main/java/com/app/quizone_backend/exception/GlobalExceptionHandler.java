package com.app.quizone_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> handleAllException(Exception e) {
        Map<String, Object> response = new HashMap<>();
        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;

        if (e instanceof BaseException baseEx) {
            response.put("message", baseEx.getErrorMessage());
            response.put("status", baseEx.getStatus());
            httpStatus = HttpStatus.valueOf(baseEx.getStatus());
        } else {
            e.printStackTrace();
            response.put("message", e.getMessage());
            response.put("errorCode", "INTERNAL_ERROR");
            response.put("status", 500);
        }
        response.put("success", false);
        response.put("timestamp", LocalDateTime.now());

        if (e instanceof BaseException) {
            e.printStackTrace();
        }

        return ResponseEntity.status(httpStatus).body(response);
    }

    @ExceptionHandler(DeleteException.class)
    public ResponseEntity<Map<String, Object>> handleCategoryDeletionException(DeleteException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", ex.getMessage());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("success", false);
        response.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> response = new HashMap<>();
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        response.put("message", errors.values().stream().findFirst().orElse("Validation failed"));
        response.put("errors", errors);
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("success", false);
        response.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
