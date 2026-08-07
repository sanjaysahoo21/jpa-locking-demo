package com.example.jpalocking.exception;

import com.example.jpalocking.service.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final StatsService statsService;

    public GlobalExceptionHandler(StatsService statsService) {
        this.statsService = statsService;
    }

    /**
     * Handles optimistic locking conflicts (version mismatch under concurrent load).
     * Returns HTTP 409 Conflict and increments the failedConflict stat counter.
     */
    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<Map<String, String>> handleOptimisticLockingFailure(ObjectOptimisticLockingFailureException ex) {
        statsService.incrementFailedConflict();
        Map<String, String> response = new HashMap<>();
        response.put("error", "Conflict detected. Please try again.");
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    /**
     * Handles requests for products that do not exist.
     * Returns HTTP 404 Not Found.
     */
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleProductNotFoundException(ProductNotFoundException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Product not found");
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles business rule violations such as insufficient stock.
     * Returns HTTP 400 Bad Request.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
