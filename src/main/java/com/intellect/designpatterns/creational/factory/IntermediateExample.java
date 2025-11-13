package com.intellect.designpatterns.creational.factory;

/**
 * INTERMEDIATE EXAMPLE: Factory Pattern with Configuration and Validation
 * 
 * Real-world scenario: Payment Processor Factory
 * - Factory with configuration
 * - Validation and error handling
 * - Support for multiple payment types
 * - Factory registry pattern
 * 
 * This demonstrates factory in a production scenario
 */
public class IntermediateExample {
    
    // Payment interface
    interface PaymentProcessor {
        void processPayment(double amount);
        boolean validatePayment(double amount);
        String getProcessorName();
    }
    
    // Concrete payment processors
    static class CreditCardProcessor implements PaymentProcessor {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing credit card payment: $" + amount);
        }
        
        @Override
        public boolean validatePayment(double amount) {
            return amount > 0 && amount <= 10000;
        }
        
        @Override
        public String getProcessorName() {
            return "CreditCard";
        }
    }
    
    static class PayPalProcessor implements PaymentProcessor {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing PayPal payment: $" + amount);
        }
        
        @Override
        public boolean validatePayment(double amount) {
            return amount > 0 && amount <= 5000;
        }
        
        @Override
        public String getProcessorName() {
            return "PayPal";
        }
    }
    
    static class BankTransferProcessor implements PaymentProcessor {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing bank transfer: $" + amount);
        }
        
        @Override
        public boolean validatePayment(double amount) {
            return amount >= 100 && amount <= 50000;
        }
        
        @Override
        public String getProcessorName() {
            return "BankTransfer";
        }
    }
    
    // ✅ Factory with validation and configuration
    static class PaymentProcessorFactory {
        // Factory method with validation
        public static PaymentProcessor createProcessor(String paymentType, double amount) {
            PaymentProcessor processor = createProcessor(paymentType);
            
            // Validate payment amount for this processor
            if (!processor.validatePayment(amount)) {
                throw new IllegalArgumentException(
                    "Invalid amount $" + amount + " for " + processor.getProcessorName()
                );
            }
            
            return processor;
        }
        
        // Basic factory method
        public static PaymentProcessor createProcessor(String paymentType) {
            return switch (paymentType.toLowerCase()) {
                case "creditcard", "cc" -> new CreditCardProcessor();
                case "paypal", "pp" -> new PayPalProcessor();
                case "banktransfer", "bt" -> new BankTransferProcessor();
                default -> throw new IllegalArgumentException("Unknown payment type: " + paymentType);
            };
        }
        
        // Factory method with configuration
        public static PaymentProcessor createProcessor(PaymentConfig config) {
            PaymentProcessor processor = createProcessor(config.getType());
            // Could apply configuration here
            return processor;
        }
    }
    
    // Configuration class
    static class PaymentConfig {
        private final String type;
        private final double minAmount;
        private final double maxAmount;
        
        public PaymentConfig(String type, double minAmount, double maxAmount) {
            this.type = type;
            this.minAmount = minAmount;
            this.maxAmount = maxAmount;
        }
        
        public String getType() { return type; }
        public double getMinAmount() { return minAmount; }
        public double getMaxAmount() { return maxAmount; }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Factory: Payment Processor ===");
        
        // Create processors
        PaymentProcessor cc = PaymentProcessorFactory.createProcessor("creditcard");
        cc.processPayment(100.0);
        
        PaymentProcessor pp = PaymentProcessorFactory.createProcessor("paypal");
        pp.processPayment(50.0);
        
        // Factory with validation
        System.out.println("\n--- Factory with Validation ---");
        try {
            PaymentProcessorFactory.createProcessor("creditcard", 15000.0); // Too large
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ✅ Benefits:
        // 1. Centralized creation logic
        // 2. Validation integrated
        // 3. Easy to add new processors
        // 4. Configuration support
    }
}

