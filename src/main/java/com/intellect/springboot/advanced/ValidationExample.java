package com.intellect.springboot.advanced;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * VALIDATION - Data Validation Framework
 * 
 * Demonstrates Bean Validation (JSR-303/JSR-380) in Spring Boot
 * 
 * Analogy: Validation = Quality check before processing
 */
@Service
@Validated  // Enable method-level validation
public class ValidationExample {
    
    /**
     * Validate method parameter
     */
    public void createUser(@Valid User user) {
        // User object is validated before method execution
        System.out.println("Creating user: " + user.getEmail());
    }
    
    /**
     * Method-level validation
     */
    public void processEmail(@Email @NotBlank String email) {
        // Email is validated
    }
    
    /**
     * Validate return value
     */
    @NotNull
    public User getUser(@Min(1) Long id) {
        // Return value is validated
        return new User();
    }
    
    /**
     * Custom validation
     */
    public void registerUser(@Valid @PhoneNumber String phone) {
        // Custom validator applied
    }
}

/**
 * Entity with validation annotations
 */
class User {
    
    @NotNull(message = "ID cannot be null")
    private Long id;
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
    
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 120, message = "Age must be at most 120")
    private Integer age;
    
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;
    
    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be positive")
    private Double salary;
    
    @NotEmpty(message = "Roles cannot be empty")
    private List<@NotBlank String> roles;
    
    @AssertTrue(message = "Terms must be accepted")
    private Boolean termsAccepted;
    
    @Past(message = "Birth date must be in the past")
    private java.time.LocalDate birthDate;
    
    @Future(message = "Expiry date must be in the future")
    private java.time.LocalDate expiryDate;
    
    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
    
    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
    
    public Boolean getTermsAccepted() { return termsAccepted; }
    public void setTermsAccepted(Boolean termsAccepted) { this.termsAccepted = termsAccepted; }
    
    public java.time.LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(java.time.LocalDate birthDate) { this.birthDate = birthDate; }
    
    public java.time.LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(java.time.LocalDate expiryDate) { this.expiryDate = expiryDate; }
}

/**
 * Custom Validator
 */
@Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER})
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PhoneNumberValidator.class)
@interface PhoneNumber {
    String message() default "Invalid phone number";
    Class<?>[] groups() default {};
    Class<? extends jakarta.validation.Payload>[] payload() default {};
}

class PhoneNumberValidator implements jakarta.validation.ConstraintValidator<PhoneNumber, String> {
    
    @Override
    public boolean isValid(String phone, jakarta.validation.ConstraintValidatorContext context) {
        if (phone == null) return true;  // Use @NotNull for null check
        return phone.matches("^\\+?[1-9]\\d{1,14}$");  // E.164 format
    }
}

/**
 * REST CONTROLLER WITH VALIDATION
 * 
 * @RestController
 * public class UserController {
 *     
 *     @PostMapping("/users")
 *     public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
 *         // User is validated automatically
 *         return ResponseEntity.ok(user);
 *     }
 *     
 *     @GetMapping("/users/{id}")
 *     public ResponseEntity<User> getUser(
 *             @PathVariable @Min(1) Long id) {
 *         return ResponseEntity.ok(new User());
 *     }
 * }
 * 
 * GLOBAL EXCEPTION HANDLER
 * 
 * @RestControllerAdvice
 * public class GlobalExceptionHandler {
 *     
 *     @ExceptionHandler(MethodArgumentNotValidException.class)
 *     public ResponseEntity<Map<String, String>> handleValidationExceptions(
 *             MethodArgumentNotValidException ex) {
 *         Map<String, String> errors = new HashMap<>();
 *         ex.getBindingResult().getAllErrors().forEach(error -> {
 *             String fieldName = ((FieldError) error).getField();
 *             String errorMessage = error.getDefaultMessage();
 *             errors.put(fieldName, errorMessage);
 *         });
 *         return ResponseEntity.badRequest().body(errors);
 *     }
 * }
 * 
 * KEY VALIDATION ANNOTATIONS:
 * 
 * @NotNull - Not null
 * @NotBlank - Not null, not empty, not whitespace
 * @NotEmpty - Not null, not empty
 * @Size - Size constraint
 * @Min / @Max - Numeric range
 * @DecimalMin / @DecimalMax - Decimal range
 * @Email - Email format
 * @Pattern - Regex pattern
 * @Past / @Future - Date constraints
 * @AssertTrue / @AssertFalse - Boolean constraints
 * @Valid - Trigger validation
 * 
 * DEPENDENCY:
 * 
 * <dependency>
 *     <groupId>org.springframework.boot</groupId>
 *     <artifactId>spring-boot-starter-validation</artifactId>
 * </dependency>
 */

