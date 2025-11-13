package com.intellect.springboot.advanced;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * EXCEPTION HANDLING - Global Exception Management
 * 
 * Demonstrates centralized exception handling in Spring Boot
 * 
 * Benefits:
 * - Consistent error responses
 * - Separation of error handling logic
 * - Better user experience
 */
@RestControllerAdvice  // Global exception handler
public class ExceptionHandlingExample {
    
    /**
     * Handle specific exception
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
    
    /**
     * Handle validation exceptions
     */
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            org.springframework.web.bind.MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }
    
    /**
     * Handle illegal argument exceptions
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException ex) {
        ErrorResponse error = new ErrorResponse(
            HttpStatus.BAD_REQUEST.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    
    /**
     * Handle all exceptions (catch-all)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "An unexpected error occurred",
            LocalDateTime.now()
        );
        // Log exception details
        ex.printStackTrace();
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    /**
     * Error Response DTO
     */
    static class ErrorResponse {
        private int status;
        private String message;
        private LocalDateTime timestamp;
        
        public ErrorResponse(int status, String message, LocalDateTime timestamp) {
            this.status = status;
            this.message = message;
            this.timestamp = timestamp;
        }
        
        // Getters
        public int getStatus() { return status; }
        public String getMessage() { return message; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
}

/**
 * Custom Exception Classes
 */
class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

class BusinessException extends RuntimeException {
    private final String errorCode;
    
    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public String getErrorCode() { return errorCode; }
}

/**
 * CONTROLLER EXAMPLE
 * 
 * @RestController
 * @RequestMapping("/api/users")
 * public class UserController {
 *     
 *     @GetMapping("/{id}")
 *     public ResponseEntity<User> getUser(@PathVariable Long id) {
 *         User user = userService.findById(id);
 *         if (user == null) {
 *             throw new ResourceNotFoundException("User not found with id: " + id);
 *         }
 *         return ResponseEntity.ok(user);
 *     }
 *     
 *     @PostMapping
 *     public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
 *         // Validation handled by @Valid
 *         return ResponseEntity.ok(userService.save(user));
 *     }
 * }
 * 
 * KEY ANNOTATIONS:
 * 
 * @RestControllerAdvice - Global exception handler
 * @ExceptionHandler - Handle specific exceptions
 * @ResponseStatus - Set HTTP status code
 * 
 * BEST PRACTICES:
 * 
 * 1. Create custom exception classes
 * 2. Use @RestControllerAdvice for global handling
 * 3. Return consistent error response format
 * 4. Log exceptions appropriately
 * 5. Don't expose internal details in production
 * 6. Map exceptions to appropriate HTTP status codes
 */

