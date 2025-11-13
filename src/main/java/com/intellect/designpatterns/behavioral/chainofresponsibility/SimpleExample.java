package com.intellect.designpatterns.behavioral.chainofresponsibility;

/**
 * SIMPLE EXAMPLE: Chain of Responsibility Pattern
 * 
 * Story: Customer Service Escalation - Request passes through chain
 * First-level support → Supervisor → Manager
 * Each handler tries to handle, if can't, passes to next
 * 
 * This demonstrates passing request along chain of handlers
 */
public class SimpleExample {
    
    // ========== REQUEST ==========
    static class SupportRequest {
        private String issue;
        private int priority;  // 1 = low, 2 = medium, 3 = high
        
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
    
    // ========== HANDLER INTERFACE ==========
    abstract static class SupportHandler {
        protected SupportHandler nextHandler;  // ✅ KEY: Reference to next handler
        
        // ✅ KEY: Set next handler in chain
        public void setNext(SupportHandler nextHandler) {
            this.nextHandler = nextHandler;
        }
        
        // ✅ KEY: Template method - try to handle, or pass to next
        public void handle(SupportRequest request) {
            if (canHandle(request)) {
                process(request);
            } else if (nextHandler != null) {
                // ✅ KEY: Pass to next handler in chain
                nextHandler.handle(request);
            } else {
                System.out.println("No handler available for: " + request.getIssue());
            }
        }
        
        // Abstract methods - each handler implements
        protected abstract boolean canHandle(SupportRequest request);
        protected abstract void process(SupportRequest request);
    }
    
    // ========== CONCRETE HANDLERS ==========
    
    static class Level1Support extends SupportHandler {
        @Override
        protected boolean canHandle(SupportRequest request) {
            return request.getPriority() <= 1;  // Handle low priority
        }
        
        @Override
        protected void process(SupportRequest request) {
            System.out.println("Level 1 Support handled: " + request.getIssue());
        }
    }
    
    static class Supervisor extends SupportHandler {
        @Override
        protected boolean canHandle(SupportRequest request) {
            return request.getPriority() <= 2;  // Handle medium priority
        }
        
        @Override
        protected void process(SupportRequest request) {
            System.out.println("Supervisor handled: " + request.getIssue());
        }
    }
    
    static class Manager extends SupportHandler {
        @Override
        protected boolean canHandle(SupportRequest request) {
            return true;  // Manager handles everything
        }
        
        @Override
        protected void process(SupportRequest request) {
            System.out.println("Manager handled: " + request.getIssue());
        }
    }
    
    // ========== CLIENT CODE ==========
    // Builds chain and sends requests
    
    public static void main(String[] args) {
        System.out.println("=== Chain of Responsibility: Support Escalation ===");
        
        // ✅ GOOD: Build chain of handlers
        SupportHandler level1 = new Level1Support();
        SupportHandler supervisor = new Supervisor();
        SupportHandler manager = new Manager();
        
        // ✅ KEY: Set up chain
        level1.setNext(supervisor);
        supervisor.setNext(manager);
        
        // ✅ GOOD: Send requests - they pass through chain
        System.out.println("\n--- Request 1: Low Priority ---");
        SupportRequest request1 = new SupportRequest("Password reset", 1);
        level1.handle(request1);  // Handled by Level 1
        
        System.out.println("\n--- Request 2: Medium Priority ---");
        SupportRequest request2 = new SupportRequest("Account issue", 2);
        level1.handle(request2);  // Passed to Supervisor
        
        System.out.println("\n--- Request 3: High Priority ---");
        SupportRequest request3 = new SupportRequest("System outage", 3);
        level1.handle(request3);  // Passed to Manager
        
        // ✅ Benefits:
        // 1. Decoupling - sender doesn't know which handler processes
        // 2. Flexibility - can add/remove handlers easily
        // 3. Single Responsibility - each handler handles specific cases
        // 4. Dynamic chain - can build chain at runtime
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Decoupling: Sender doesn't know which handler processes request
 * 2. Flexibility: Can add/remove handlers easily
 * 3. Single Responsibility: Each handler handles specific cases
 * 4. Dynamic Chain: Can build chain at runtime
 * 
 * USE WHEN:
 * - Multiple objects can handle a request
 * - Want to decouple sender and receiver
 * - Want to specify handlers dynamically
 * - Don't know which handler will process request
 */

