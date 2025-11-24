package com.intellect.systemdesign.antipatterns;

import java.sql.*;
import java.util.Base64;

/**
 * SECURITY ANTI-PATTERNS
 * 
 * Common security mistakes that expose systems to vulnerabilities
 * 
 * These patterns create security holes that attackers can exploit
 */
public class SecurityAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: SQL Injection
     * 
     * Problem: Concatenating user input directly into SQL queries
     * 
     * Risk: Attackers can execute arbitrary SQL commands
     */
    static class SQLInjectionAntiPattern {
        // ❌ BAD: SQL injection vulnerability
        public class UserService {
            public User getUser(String username) {
                // ❌ BAD: Direct string concatenation
                String sql = "SELECT * FROM users WHERE username = '" + username + "'";
                
                // ❌ PROBLEM: If username = "admin' OR '1'='1"
                // SQL becomes: SELECT * FROM users WHERE username = 'admin' OR '1'='1'
                // This returns ALL users!
                
                try (Statement stmt = connection.createStatement()) {
                    ResultSet rs = stmt.executeQuery(sql);
                    // ...
                }
                return null;
            }
        }
        
        // ✅ GOOD: Use PreparedStatement
        // String sql = "SELECT * FROM users WHERE username = ?";
        // PreparedStatement pstmt = connection.prepareStatement(sql);
        // pstmt.setString(1, username);
    }
    
    /**
     * ANTI-PATTERN 2: Hardcoded Secrets
     * 
     * Problem: Secrets (passwords, API keys) in source code
     * 
     * Risk: Secrets exposed in version control, accessible to anyone
     */
    static class HardcodedSecretsAntiPattern {
        // ❌ BAD: Hardcoded secrets
        public class DatabaseConnection {
            private static final String PASSWORD = "MySecretPassword123!";  // ❌ BAD
            private static final String API_KEY = "sk_live_1234567890abcdef";  // ❌ BAD
            private static final String JWT_SECRET = "my-secret-key";  // ❌ BAD
            
            // ❌ PROBLEM:
            // - Secrets in source code
            // - Committed to version control
            // - Accessible to all developers
            // - Can't rotate without code change
        }
        
        // ✅ GOOD: Use environment variables or secret management
        // String password = System.getenv("DB_PASSWORD");
        // Or use Spring Cloud Config, AWS Secrets Manager, etc.
    }
    
    /**
     * ANTI-PATTERN 3: No Input Validation
     * 
     * Problem: Not validating user input
     * 
     * Risk: Malicious input can cause errors, data corruption, or attacks
     */
    static class NoInputValidationAntiPattern {
        // ❌ BAD: No input validation
        public class UserController {
            public void createUser(String email, int age) {
                // ❌ BAD: No validation
                User user = new User();
                user.setEmail(email);  // Could be anything!
                user.setAge(age);      // Could be negative or 10000!
                
                userRepository.save(user);
                
                // ❌ PROBLEM:
                // - email could be "'; DROP TABLE users; --"
                // - age could be -100 or 999999
                // - No protection against malicious input
            }
        }
        
        // ✅ GOOD: Validate all input
        // @Email
        // @Min(0) @Max(120)
        // public void createUser(@Valid User user) { ... }
    }
    
    /**
     * ANTI-PATTERN 4: Weak Authentication
     * 
     * Problem: Weak password policies, no MFA, session hijacking
     * 
     * Risk: Easy to compromise user accounts
     */
    static class WeakAuthenticationAntiPattern {
        // ❌ BAD: Weak authentication
        public class AuthService {
            public boolean authenticate(String username, String password) {
                // ❌ BAD: No password complexity requirements
                // ❌ BAD: No rate limiting on login attempts
                // ❌ BAD: No MFA
                // ❌ BAD: Passwords stored in plain text
                
                User user = userRepository.findByUsername(username);
                if (user != null && user.getPassword().equals(password)) {  // ❌ Plain text!
                    return true;
                }
                return false;
            }
            
            // ❌ PROBLEM:
            // - Weak passwords allowed
            // - No brute force protection
            // - Passwords in plain text
            // - No multi-factor authentication
        }
        
        // ✅ GOOD: Strong authentication
        // - Password hashing (bcrypt, Argon2)
        // - Password complexity requirements
        // - Rate limiting
        // - MFA support
        // - Session management
    }
    
    /**
     * ANTI-PATTERN 5: Insecure Direct Object Reference (IDOR)
     * 
     * Problem: Exposing internal IDs, no authorization checks
     * 
     * Risk: Users can access other users' data
     */
    static class IDORAntiPattern {
        // ❌ BAD: No authorization check
        @org.springframework.web.bind.annotation.RestController
        public class UserController {
            @org.springframework.web.bind.annotation.GetMapping("/users/{id}")
            public User getUser(@org.springframework.web.bind.annotation.PathVariable Long id) {
                // ❌ BAD: No check if user has permission
                return userRepository.findById(id);
                
                // ❌ PROBLEM:
                // - User can access any user's data by changing ID
                // - GET /users/1, /users/2, /users/3 - all accessible
                // - No authorization check
            }
        }
        
        // ✅ GOOD: Check authorization
        // User currentUser = getCurrentUser();
        // if (!currentUser.getId().equals(id) && !currentUser.isAdmin()) {
        //     throw new UnauthorizedException();
        // }
    }
    
    /**
     * ANTI-PATTERN 6: Sensitive Data in Logs
     * 
     * Problem: Logging passwords, credit cards, tokens
     * 
     * Risk: Sensitive data exposed in log files
     */
    static class SensitiveDataInLogsAntiPattern {
        // ❌ BAD: Logging sensitive data
        public class PaymentService {
            public void processPayment(String cardNumber, String cvv, String password) {
                // ❌ BAD: Logging sensitive data
                logger.info("Processing payment for card: " + cardNumber);
                logger.info("CVV: " + cvv);
                logger.info("Password: " + password);
                
                // ❌ PROBLEM:
                // - Sensitive data in log files
                // - Accessible to anyone with log access
                // - Compliance violations (PCI-DSS, GDPR)
            }
        }
        
        // ✅ GOOD: Don't log sensitive data
        // logger.info("Processing payment for card: ****-****-****-1234");
        // Or use log masking
    }
    
    /**
     * ANTI-PATTERN 7: No HTTPS
     * 
     * Problem: Transmitting data over unencrypted HTTP
     * 
     * Risk: Data intercepted in transit
     */
    static class NoHTTPSAntiPattern {
        // ❌ BAD: HTTP instead of HTTPS
        // http://api.example.com/users  // ❌ BAD
        
        // ❌ PROBLEM:
        // - Data transmitted in plain text
        // - Can be intercepted
        // - Man-in-the-middle attacks
        // - Credentials exposed
        
        // ✅ GOOD: Always use HTTPS
        // https://api.example.com/users
    }
    
    /**
     * ANTI-PATTERN 8: Weak Encryption
     * 
     * Problem: Using weak or deprecated encryption algorithms
     * 
     * Risk: Encrypted data can be decrypted
     */
    static class WeakEncryptionAntiPattern {
        // ❌ BAD: Weak encryption
        public class EncryptionService {
            public String encrypt(String data) {
                // ❌ BAD: Base64 is NOT encryption, just encoding!
                return Base64.getEncoder().encodeToString(data.getBytes());
                
                // ❌ BAD: MD5 for password hashing (deprecated, insecure)
                // MessageDigest md = MessageDigest.getInstance("MD5");
                
                // ❌ PROBLEM:
                // - Base64 is easily reversible
                // - MD5 is broken
                // - Weak algorithms can be cracked
            }
        }
        
        // ✅ GOOD: Use strong encryption
        // - AES-256 for encryption
        // - bcrypt/Argon2 for password hashing
        // - TLS 1.3 for transport
    }
    
    /**
     * ANTI-PATTERN 9: No Rate Limiting
     * 
     * Problem: No protection against brute force attacks
     * 
     * Risk: Attackers can try unlimited login attempts
     */
    static class NoRateLimitingSecurityAntiPattern {
        // ❌ BAD: No rate limiting
        @org.springframework.web.bind.annotation.RestController
        public class AuthController {
            @org.springframework.web.bind.annotation.PostMapping("/login")
            public ResponseEntity login(String username, String password) {
                // ❌ BAD: No rate limiting
                // Attacker can try 1000 passwords/second
                
                if (authService.authenticate(username, password)) {
                    return ResponseEntity.ok().build();
                }
                return ResponseEntity.status(401).build();
            }
        }
        
        // ✅ GOOD: Implement rate limiting
        // - Limit login attempts per IP
        // - Account lockout after failed attempts
        // - CAPTCHA after multiple failures
    }
    
    /**
     * ANTI-PATTERN 10: Exposed Error Messages
     * 
     * Problem: Detailed error messages expose system internals
     * 
     * Risk: Information disclosure helps attackers
     */
    static class ExposedErrorMessagesAntiPattern {
        // ❌ BAD: Exposing internal details
        public class DatabaseService {
            public User getUser(Long id) {
                try {
                    return userRepository.findById(id);
                } catch (Exception e) {
                    // ❌ BAD: Exposing stack trace and internal details
                    throw new RuntimeException("Error in getUser: " + e.getMessage() + 
                        "\nStack trace: " + java.util.Arrays.toString(e.getStackTrace()));
                    
                    // ❌ PROBLEM:
                    // - Stack traces reveal code structure
                    // - Database errors reveal schema
                    // - Helps attackers understand system
                }
            }
        }
        
        // ✅ GOOD: Generic error messages
        // throw new UserNotFoundException("User not found");
        // Log detailed error internally, return generic message to user
    }
    
    // Helper classes
    static Connection connection;
    static class User {
        String getPassword() { return null; }
        void setEmail(String e) {}
        void setAge(int a) {}
        Long getId() { return null; }
        boolean isAdmin() { return false; }
    }
    static class UserRepository {
        User findByUsername(String u) { return null; }
        User findById(Long id) { return null; }
        void save(User u) {}
    }
    static class AuthService {
        boolean authenticate(String u, String p) { return false; }
    }
    static class Logger {
        void info(String msg) {}
    }
    static Logger logger = new Logger();
    static class ResponseEntity {
        static ResponseEntity ok() { return null; }
        static ResponseEntity status(int code) { return null; }
        ResponseEntity build() { return this; }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Security Anti-Patterns ===\n");
        System.out.println("1. SQL Injection - String concatenation in SQL");
        System.out.println("2. Hardcoded Secrets - Secrets in source code");
        System.out.println("3. No Input Validation - Unvalidated user input");
        System.out.println("4. Weak Authentication - No password policies");
        System.out.println("5. IDOR - No authorization checks");
        System.out.println("6. Sensitive Data in Logs - Logging passwords/CCs");
        System.out.println("7. No HTTPS - Unencrypted communication");
        System.out.println("8. Weak Encryption - Deprecated algorithms");
        System.out.println("9. No Rate Limiting - Brute force vulnerability");
        System.out.println("10. Exposed Error Messages - Information disclosure");
    }
}

/**
 * SECURITY BEST PRACTICES:
 * 
 * 1. Always use parameterized queries (PreparedStatement)
 * 2. Store secrets in environment variables or secret managers
 * 3. Validate and sanitize all user input
 * 4. Use strong password hashing (bcrypt, Argon2)
 * 5. Implement proper authorization checks
 * 6. Never log sensitive data
 * 7. Always use HTTPS in production
 * 8. Use strong encryption algorithms
 * 9. Implement rate limiting and account lockout
 * 10. Return generic error messages to users
 * 11. Keep dependencies updated
 * 12. Regular security audits
 * 13. Implement security headers (CSP, HSTS, etc.)
 * 14. Use least privilege principle
 * 15. Regular penetration testing
 */

