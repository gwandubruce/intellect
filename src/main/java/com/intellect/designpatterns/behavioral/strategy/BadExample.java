package com.intellect.designpatterns.behavioral.strategy;

/**
 * BAD EXAMPLE: Not Using Strategy Pattern
 * 
 * Problem: Using if/else or switch statements
 */
public class BadExample {
    
    // ❌ BAD: Using if/else or switch for different algorithms
    static class PaymentProcessor {
        public void processPayment(String paymentType, double amount) {
            // ❌ PROBLEM: Must modify this method to add new payment type
            switch (paymentType.toLowerCase()) {
                case "creditcard":
                    // Credit card processing logic
                    System.out.println("Processing credit card: $" + amount);
                    break;
                case "paypal":
                    // PayPal processing logic
                    System.out.println("Processing PayPal: $" + amount);
                    break;
                case "bitcoin":
                    // Bitcoin processing logic
                    System.out.println("Processing Bitcoin: $" + amount);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown payment type");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Problems without Strategy:");
        System.out.println("1. Must modify code to add new payment type");
        System.out.println("2. Violates Open/Closed Principle");
        System.out.println("3. Hard to test each algorithm separately");
        System.out.println("4. Can't switch algorithms at runtime easily");
    }
}

/**
 * SOLUTION:
 * Use Strategy pattern - each algorithm in separate class
 * Can add new strategies without modifying existing code
 */

