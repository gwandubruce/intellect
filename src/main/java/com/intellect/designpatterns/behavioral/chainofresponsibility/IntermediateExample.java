package com.intellect.designpatterns.behavioral.chainofresponsibility;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Chain of Responsibility with Logger Chain
 * 
 * Real-world scenario: Multi-level logging system
 * - Different log levels (DEBUG, INFO, WARN, ERROR)
 * - Chain of loggers (Console → File → Database → Email)
 * - Each handler processes or passes to next
 * - Configurable chain order
 * 
 * This demonstrates chain of responsibility in a production scenario
 */
public class IntermediateExample {
    
    // Request
    static class LogRequest {
        private String level;
        private String message;
        private long timestamp;
        
        public LogRequest(String level, String message) {
            this.level = level;
            this.message = message;
            this.timestamp = System.currentTimeMillis();
        }
        
        public String getLevel() { return level; }
        public String getMessage() { return message; }
        public long getTimestamp() { return timestamp; }
    }
    
    // Handler interface
    abstract static class Logger {
        protected Logger nextLogger;
        protected String level;
        
        public Logger(String level) {
            this.level = level;
        }
        
        public void setNext(Logger nextLogger) {
            this.nextLogger = nextLogger;
        }
        
        // ✅ Template method - try to handle or pass to next
        public void log(LogRequest request) {
            if (canHandle(request)) {
                handle(request);
            }
            
            // ✅ Pass to next handler (even if handled, for multiple handlers)
            if (nextLogger != null) {
                nextLogger.log(request);
            }
        }
        
        protected abstract boolean canHandle(LogRequest request);
        protected abstract void handle(LogRequest request);
    }
    
    // Concrete handlers
    static class ConsoleLogger extends Logger {
        public ConsoleLogger() {
            super("CONSOLE");
        }
        
        @Override
        protected boolean canHandle(LogRequest request) {
            return true;  // Console handles all levels
        }
        
        @Override
        protected void handle(LogRequest request) {
            System.out.println("[CONSOLE] " + request.getLevel() + ": " + request.getMessage());
        }
    }
    
    static class FileLogger extends Logger {
        public FileLogger() {
            super("FILE");
        }
        
        @Override
        protected boolean canHandle(LogRequest request) {
            // File handles INFO and above
            return Arrays.asList("INFO", "WARN", "ERROR").contains(request.getLevel());
        }
        
        @Override
        protected void handle(LogRequest request) {
            System.out.println("[FILE] Writing to log file: " + request.getLevel() + ": " + request.getMessage());
        }
    }
    
    static class DatabaseLogger extends Logger {
        public DatabaseLogger() {
            super("DATABASE");
        }
        
        @Override
        protected boolean canHandle(LogRequest request) {
            // Database handles WARN and ERROR
            return Arrays.asList("WARN", "ERROR").contains(request.getLevel());
        }
        
        @Override
        protected void handle(LogRequest request) {
            System.out.println("[DATABASE] Storing log: " + request.getLevel() + ": " + request.getMessage());
        }
    }
    
    static class EmailLogger extends Logger {
        public EmailLogger() {
            super("EMAIL");
        }
        
        @Override
        protected boolean canHandle(LogRequest request) {
            // Email only for ERROR
            return "ERROR".equals(request.getLevel());
        }
        
        @Override
        protected void handle(LogRequest request) {
            System.out.println("[EMAIL] Sending alert email: " + request.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Chain of Responsibility: Logger Chain ===");
        
        // ✅ Build chain
        Logger consoleLogger = new ConsoleLogger();
        Logger fileLogger = new FileLogger();
        Logger databaseLogger = new DatabaseLogger();
        Logger emailLogger = new EmailLogger();
        
        consoleLogger.setNext(fileLogger);
        fileLogger.setNext(databaseLogger);
        databaseLogger.setNext(emailLogger);
        
        // Send log requests
        System.out.println("\n--- DEBUG Log ---");
        consoleLogger.log(new LogRequest("DEBUG", "Debug message"));
        
        System.out.println("\n--- INFO Log ---");
        consoleLogger.log(new LogRequest("INFO", "Info message"));
        
        System.out.println("\n--- WARN Log ---");
        consoleLogger.log(new LogRequest("WARN", "Warning message"));
        
        System.out.println("\n--- ERROR Log ---");
        consoleLogger.log(new LogRequest("ERROR", "Error message"));
        
        // ✅ Benefits:
        // 1. Flexible chain - can add/remove handlers
        // 2. Multiple handlers - can process same request
        // 3. Decoupling - sender doesn't know handlers
        // 4. Dynamic chain - build at runtime
    }
}

