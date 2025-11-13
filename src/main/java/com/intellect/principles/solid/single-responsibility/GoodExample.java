package com.intellect.principles.solid.single.responsibility;

/**
 * GOOD EXAMPLE: Single Responsibility Principle Applied
 * 
 * Story: Restaurant staff - each person has one clear job
 * - Chef cooks
 * - Waiter serves
 * - Cashier handles payments
 * 
 * Each class has ONE responsibility and ONE reason to change
 */
public class GoodExample {
    
    // ✅ GOOD: User class only holds user data
    // Responsibility: Represent user information
    // Reason to change: User data structure changes
    static class User {
        private String name;
        private String email;
        private int age;
        
        public User(String name, String email, int age) {
            this.name = name;
            this.email = email;
            this.age = age;
        }
        
        // Getters
        public String getName() { return name; }
        public String getEmail() { return email; }
        public int getAge() { return age; }
        
        // Only data-related methods, no business logic
    }
    
    // ✅ GOOD: Separate class for validation
    // Responsibility: Validate user data
    // Reason to change: Validation rules change
    static class UserValidator {
        public boolean isValid(User user) {
            return user != null
                && isValidName(user.getName())
                && isValidEmail(user.getEmail())
                && isValidAge(user.getAge());
        }
        
        private boolean isValidName(String name) {
            return name != null && !name.trim().isEmpty() && name.length() >= 2;
        }
        
        private boolean isValidEmail(String email) {
            return email != null && email.contains("@") && email.contains(".");
        }
        
        private boolean isValidAge(int age) {
            return age > 0 && age < 150;
        }
    }
    
    // ✅ GOOD: Separate class for database operations
    // Responsibility: Persist user data
    // Reason to change: Database technology or schema changes
    static class UserRepository {
        public void save(User user) {
            // Database save logic
            System.out.println("Saving user to database: " + user.getName());
            // Actual database code would go here
        }
        
        public User findById(int id) {
            // Database find logic
            System.out.println("Finding user with id: " + id);
            // Actual database code would go here
            return null;
        }
        
        public void delete(int id) {
            // Database delete logic
            System.out.println("Deleting user with id: " + id);
        }
    }
    
    // ✅ GOOD: Separate class for email operations
    // Responsibility: Send emails
    // Reason to change: Email service provider or format changes
    static class EmailService {
        public void sendWelcomeEmail(User user) {
            String subject = "Welcome!";
            String body = "Hello " + user.getName() + ", welcome to our platform!";
            sendEmail(user.getEmail(), subject, body);
        }
        
        public void sendPasswordResetEmail(User user) {
            String subject = "Password Reset";
            String body = "Hello " + user.getName() + ", click here to reset your password.";
            sendEmail(user.getEmail(), subject, body);
        }
        
        private void sendEmail(String to, String subject, String body) {
            // Email sending logic
            System.out.println("Sending email to: " + to);
            System.out.println("Subject: " + subject);
            System.out.println("Body: " + body);
            // Actual email sending code would go here
        }
    }
    
    // ✅ GOOD: Service class coordinates other classes
    // Responsibility: Orchestrate user operations
    // Reason to change: Business workflow changes
    static class UserService {
        private final UserValidator validator;
        private final UserRepository repository;
        private final EmailService emailService;
        
        public UserService(UserValidator validator, UserRepository repository, EmailService emailService) {
            this.validator = validator;
            this.repository = repository;
            this.emailService = emailService;
        }
        
        public void registerUser(User user) {
            // Validate
            if (!validator.isValid(user)) {
                throw new IllegalArgumentException("Invalid user data");
            }
            
            // Save
            repository.save(user);
            
            // Send welcome email
            emailService.sendWelcomeEmail(user);
        }
    }
    
    public static void main(String[] args) {
        // Create instances
        UserValidator validator = new UserValidator();
        UserRepository repository = new UserRepository();
        EmailService emailService = new EmailService();
        UserService userService = new UserService(validator, repository, emailService);
        
        // Create user
        User user = new User("John Doe", "john@example.com", 30);
        
        // Register user - each class does its one job
        userService.registerUser(user);
        
        System.out.println("\n✅ Benefits of SRP:");
        System.out.println("1. Each class has one clear responsibility");
        System.out.println("2. Easy to test each class independently");
        System.out.println("3. Easy to modify - change validation without touching database code");
        System.out.println("4. Easy to understand - class name tells you what it does");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. **Maintainability**: Changes are isolated to one class
 * 2. **Testability**: Each class can be tested independently
 * 3. **Readability**: Clear what each class does
 * 4. **Reusability**: Classes can be reused in different contexts
 * 5. **Flexibility**: Easy to swap implementations (e.g., different email service)
 */

