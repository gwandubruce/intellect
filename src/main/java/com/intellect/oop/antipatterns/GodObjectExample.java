package com.intellect.oop.antipatterns;

/**
 * GOD OBJECT ANTI-PATTERN
 * 
 * Problem: Class that does everything - violates SRP
 * 
 * Analogy: Swiss Army knife that tries to do everything poorly
 */
public class GodObjectExample {
    
    // ❌ BAD: God Object - does everything!
    static class GodObject {
        // User management
        private String userName;
        private String userEmail;
        
        // Database operations
        public void saveToDatabase() { }
        public void loadFromDatabase() { }
        public void deleteFromDatabase() { }
        
        // Email operations
        public void sendEmail() { }
        public void sendSMS() { }
        
        // Validation
        public void validateUser() { }
        public void validateEmail() { }
        
        // Logging
        public void logAction() { }
        public void logError() { }
        
        // Reporting
        public void generateReport() { }
        public void exportToPDF() { }
        public void exportToExcel() { }
        
        // File operations
        public void readFile() { }
        public void writeFile() { }
        
        // Network operations
        public void makeHTTPRequest() { }
        public void parseJSON() { }
        
        // Business logic
        public void calculateTax() { }
        public void processPayment() { }
        public void generateInvoice() { }
        
        // ... and many more responsibilities!
    }
    
    public static void main(String[] args) {
        System.out.println("❌ God Object Problems:");
        System.out.println("1. Too many responsibilities");
        System.out.println("2. Violates Single Responsibility Principle");
        System.out.println("3. Hard to test");
        System.out.println("4. Hard to maintain");
        System.out.println("5. Hard to understand");
        System.out.println("\nSolution: Split into separate classes");
    }
}

/**
 * SOLUTION:
 * 
 * Split into:
 * - User (data only)
 * - UserRepository (database)
 * - EmailService (email)
 * - ValidationService (validation)
 * - Logger (logging)
 * - ReportGenerator (reporting)
 * - FileService (file operations)
 * - etc.
 */

