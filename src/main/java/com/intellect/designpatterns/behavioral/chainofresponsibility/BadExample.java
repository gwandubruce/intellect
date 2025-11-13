package com.intellect.designpatterns.behavioral.chainofresponsibility;

/**
 * BAD EXAMPLE: Centralized Handler with if-else Chain
 * 
 * Problem: All handling logic in one place, hard to maintain
 * 
 * Anti-patterns demonstrated:
 * - Centralized if-else chain
 * - Hard to add/remove handlers
 * - Violates Open/Closed Principle
 * - Tight coupling
 */
public class BadExample {
    
    static class SupportRequest {
        private String issue;
        private int priority;
        
        public SupportRequest(String issue, int priority) {
            this.issue = issue;
            this.priority = priority;
        }
        
        public String getIssue() {
            return issue;
        }
        
        public int getPriority() {
            return priority;
        }
    }
    
    // ❌ BAD: Centralized handler with if-else chain
    static class SupportSystem {
        // ❌ PROBLEM: All handling logic in one method
        public void handleRequest(SupportRequest request) {
            // ❌ PROBLEM: Hard-coded if-else chain
            if (request.getPriority() <= 1) {
                System.out.println("Level 1 Support handled: " + request.getIssue());
            } else if (request.getPriority() <= 2) {
                System.out.println("Supervisor handled: " + request.getIssue());
            } else if (request.getPriority() <= 3) {
                System.out.println("Manager handled: " + request.getIssue());
            } else {
                System.out.println("No handler available for: " + request.getIssue());
            }
            
            // ❌ PROBLEM: What if we need to add new handler?
            // Must modify this method - violates Open/Closed Principle
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Centralized Handler ===");
        
        SupportSystem system = new SupportSystem();
        
        System.out.println("\n--- Request 1: Low Priority ---");
        SupportRequest request1 = new SupportRequest("Password reset", 1);
        system.handleRequest(request1);
        
        System.out.println("\n--- Request 2: Medium Priority ---");
        SupportRequest request2 = new SupportRequest("Account issue", 2);
        system.handleRequest(request2);
        
        System.out.println("\n--- Request 3: High Priority ---");
        SupportRequest request3 = new SupportRequest("System outage", 3);
        system.handleRequest(request3);
        
        // ❌ PROBLEMS:
        // 1. Hard to extend - must modify existing code
        // 2. Violates Open/Closed Principle
        // 3. Tight coupling - all logic in one place
        // 4. Hard to test - can't test handlers independently
        // 5. Not flexible - can't change chain order easily
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Hard to Extend: Must modify existing code to add handlers
 * 2. Violates Open/Closed: Open for modification, not extension
 * 3. Tight Coupling: All handling logic in one place
 * 4. Hard to Test: Can't test handlers independently
 * 5. Not Flexible: Can't change chain order or add handlers dynamically
 * 
 * SOLUTION: Use Chain of Responsibility Pattern!
 */

