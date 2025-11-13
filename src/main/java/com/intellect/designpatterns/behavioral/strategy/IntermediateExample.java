package com.intellect.designpatterns.behavioral.strategy;

import java.util.List;

/**
 * INTERMEDIATE EXAMPLE: Strategy Pattern with Payment Processing
 * 
 * Real-world scenario: E-commerce payment processing
 * - Multiple payment strategies (CreditCard, PayPal, BankTransfer)
 * - Strategy selection based on user choice
 * - Payment validation and processing
 * - Strategy with context (payment amount, currency)
 * 
 * This demonstrates strategy in a production scenario
 */
public class IntermediateExample {
    
    // Strategy interface
    interface PaymentStrategy {
        boolean processPayment(double amount, String currency);
        boolean validatePayment(double amount);
        String getStrategyName();
        double getProcessingFee();
    }
    
    // Context class
    static class PaymentProcessor {
        private PaymentStrategy strategy;
        private double amount;
        private String currency;
        
        public PaymentProcessor(PaymentStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void setStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void setAmount(double amount) {
            this.amount = amount;
        }
        
        public void setCurrency(String currency) {
            this.currency = currency;
        }
        
        public boolean process() {
            if (!strategy.validatePayment(amount)) {
                System.out.println("Payment validation failed for " + strategy.getStrategyName());
                return false;
            }
            
            double totalAmount = amount + strategy.getProcessingFee();
            System.out.println(String.format(
                "Processing payment: $%.2f (Fee: $%.2f, Total: $%.2f) via %s",
                amount, strategy.getProcessingFee(), totalAmount, strategy.getStrategyName()
            ));
            
            return strategy.processPayment(totalAmount, currency);
        }
    }
    
    // Concrete strategies
    static class CreditCardStrategy implements PaymentStrategy {
        private final double feeRate = 0.03;  // 3% fee
        
        @Override
        public boolean processPayment(double amount, String currency) {
            System.out.println("Processing credit card payment...");
            // Simulate payment processing
            return true;
        }
        
        @Override
        public boolean validatePayment(double amount) {
            return amount > 0 && amount <= 10000;
        }
        
        @Override
        public String getStrategyName() {
            return "Credit Card";
        }
        
        @Override
        public double getProcessingFee() {
            return amount * feeRate;
        }
        
        private double amount;
        public void setAmount(double amount) {
            this.amount = amount;
        }
    }
    
    static class PayPalStrategy implements PaymentStrategy {
        private final double flatFee = 0.30;
        
        @Override
        public boolean processPayment(double amount, String currency) {
            System.out.println("Processing PayPal payment...");
            return true;
        }
        
        @Override
        public boolean validatePayment(double amount) {
            return amount > 0 && amount <= 5000;
        }
        
        @Override
        public String getStrategyName() {
            return "PayPal";
        }
        
        @Override
        public double getProcessingFee() {
            return flatFee;
        }
    }
    
    static class BankTransferStrategy implements PaymentStrategy {
        @Override
        public boolean processPayment(double amount, String currency) {
            System.out.println("Processing bank transfer...");
            return true;
        }
        
        @Override
        public boolean validatePayment(double amount) {
            return amount >= 100 && amount <= 50000;
        }
        
        @Override
        public String getStrategyName() {
            return "Bank Transfer";
        }
        
        @Override
        public double getProcessingFee() {
            return 0.0;  // No fee for bank transfer
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Strategy: Payment Processing ===");
        
        PaymentProcessor processor = new PaymentProcessor(new CreditCardStrategy());
        processor.setAmount(100.0);
        processor.setCurrency("USD");
        processor.process();
        
        // ✅ Switch strategy at runtime
        System.out.println("\n--- Switching to PayPal ---");
        processor.setStrategy(new PayPalStrategy());
        processor.process();
        
        System.out.println("\n--- Switching to Bank Transfer ---");
        processor.setStrategy(new BankTransferStrategy());
        processor.setAmount(500.0);
        processor.process();
        
        // ✅ Benefits:
        // 1. Runtime strategy selection
        // 2. Easy to add new payment methods
        // 3. Each strategy encapsulates its logic
        // 4. Context doesn't know strategy details
    }
}

