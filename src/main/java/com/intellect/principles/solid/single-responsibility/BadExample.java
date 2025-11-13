package com.intellect.principles.solid.single.responsibility;

import java.util.regex.Pattern;

/**
 * BAD EXAMPLE: Violating Single Responsibility Principle
 * 
 * Story: One person trying to do everything in a restaurant
 * - Cooks food
 * - Serves customers
 * - Handles payments
 * - Cleans dishes
 * - Manages inventory
 * 
 * This class has MULTIPLE responsibilities and MULTIPLE reasons to change!
 */
public class BadExample {
    
    // ❌ BAD: This class does EVERYTHING!
    // Violates SRP - has multiple responsibilities:
    // 1. User data representation
    // 2. Validation
    // 3. Database operations
    // 4. Email sending
    // 5. Logging
    // 6. Report generation
    static class User {
        private String name;
        private String email;
        private int age;
        
        public User(String name, String email, int age) {
            this.name = name;
            this.email = email;
            this.age = age;
        }
        
        // ❌ RESPONSIBILITY 1: Data representation (OK, but mixed with others)
        public String getName() { return name; }
        public String getEmail() { return email; }
        public int getAge() { return age; }
        
        // ❌ RESPONSIBILITY 2: Validation (should be separate)
        public boolean isValid() {
            if (name == null || name.trim().isEmpty()) {
                return false;
            }
            if (email == null || !email.contains("@")) {
                return false;
            }
            if (age < 0 || age > 150) {
                return false;
            }
            return true;
        }
        
        // ❌ RESPONSIBILITY 3: Database operations (should be separate)
        public void save() {
            // Database connection
            System.out.println("Connecting to database...");
            System.out.println("Saving user: " + name);
            // SQL: INSERT INTO users...
            System.out.println("User saved to database");
        }
        
        public void load(int id) {
            System.out.println("Loading user with id: " + id);
            // SQL: SELECT * FROM users WHERE id = ...
        }
        
        public void delete() {
            System.out.println("Deleting user from database");
            // SQL: DELETE FROM users...
        }
        
        // ❌ RESPONSIBILITY 4: Email operations (should be separate)
        public void sendWelcomeEmail() {
            System.out.println("Connecting to email server...");
            System.out.println("Sending welcome email to: " + email);
            // Email sending logic
        }
        
        public void sendPasswordResetEmail() {
            System.out.println("Sending password reset email to: " + email);
            // Email sending logic
        }
        
        // ❌ RESPONSIBILITY 5: Logging (should be separate)
        public void logUserAction(String action) {
            System.out.println("Logging action: " + action + " for user: " + name);
            // Write to log file
        }
        
        // ❌ RESPONSIBILITY 6: Report generation (should be separate)
        public String generateReport() {
            StringBuilder report = new StringBuilder();
            report.append("User Report\n");
            report.append("Name: ").append(name).append("\n");
            report.append("Email: ").append(email).append("\n");
            report.append("Age: ").append(age).append("\n");
            return report.toString();
        }
        
        // ❌ RESPONSIBILITY 7: File operations (should be separate)
        public void exportToCSV(String filename) {
            System.out.println("Exporting user to CSV: " + filename);
            // CSV export logic
        }
    }
    
    public static void main(String[] args) {
        User user = new User("John Doe", "john@example.com", 30);
        
        // This class does too many things!
        user.isValid();           // Validation
        user.save();              // Database
        user.sendWelcomeEmail();  // Email
        user.logUserAction("login"); // Logging
        user.generateReport();    // Reporting
        user.exportToCSV("user.csv"); // File operations
        
        System.out.println("\n❌ Problems with this design:");
        System.out.println("1. Multiple reasons to change:");
        System.out.println("   - Database schema changes → modify User class");
        System.out.println("   - Email format changes → modify User class");
        System.out.println("   - Validation rules change → modify User class");
        System.out.println("   - Logging format changes → modify User class");
        System.out.println();
        System.out.println("2. Hard to test:");
        System.out.println("   - Can't test validation without database");
        System.out.println("   - Can't test email without database");
        System.out.println();
        System.out.println("3. Hard to reuse:");
        System.out.println("   - Can't use User in different context");
        System.out.println("   - Tightly coupled to database and email");
        System.out.println();
        System.out.println("4. Violates SRP:");
        System.out.println("   - Class has 7+ responsibilities!");
        System.out.println("   - Should be split into separate classes");
    }
}

/**
 * SUMMARY OF PROBLEMS:
 * 
 * 1. ❌ Multiple Responsibilities: User class does validation, database, email, logging, reporting
 * 2. ❌ Multiple Reasons to Change: Any change affects the entire class
 * 3. ❌ Hard to Test: Can't test one feature without others
 * 4. ❌ Hard to Reuse: Tightly coupled to specific implementations
 * 5. ❌ Hard to Maintain: Changes in one area affect everything
 * 6. ❌ Violates SRP: Should have one responsibility, one reason to change
 */

