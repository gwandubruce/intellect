package com.intellect.designpatterns.structural.adapter;

/**
 * BAD EXAMPLE: Not Using Adapter Pattern
 * 
 * Problem: Directly modifying code or creating tight coupling
 * 
 * Shows what happens without adapter pattern
 */
public class BadExample {
    
    // ❌ BAD: Client directly depends on incompatible interfaces
    static class PaymentService {
        // ❌ PROBLEM: Direct dependency on specific implementations
        private PayPalSDK paypal;
        private StripeSDK stripe;
        
        public PaymentService() {
            this.paypal = new PayPalSDK();
            this.stripe = new StripeSDK();
        }
        
        // ❌ PROBLEM: Must handle different interfaces in client code
        public boolean processPayment(String provider, double amount, String currency) {
            if (provider.equals("PayPal")) {
                // ❌ PROBLEM: Client knows PayPal's specific interface
                if (!currency.equals("USD")) {
                    // Currency conversion logic mixed in client
                    System.out.println("Converting to USD");
                }
                return paypal.makePayment(amount);
            } else if (provider.equals("Stripe")) {
                // ❌ PROBLEM: Client knows Stripe's specific interface
                int cents = (int) (amount * 100);
                return stripe.charge(cents, currency);
            }
            return false;
        }
        
        // ❌ PROBLEM: Adding new provider requires modifying this class
        // Violates Open/Closed Principle!
    }
    
    // Incompatible interfaces (same as before)
    static class PayPalSDK {
        public boolean makePayment(double amountInDollars) {
            return true;
        }
    }
    
    static class StripeSDK {
        public boolean charge(int amountInCents, String currencyCode) {
            return true;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Problems without Adapter:");
        System.out.println("1. Client code knows about incompatible interfaces");
        System.out.println("2. Adding new provider requires modifying client");
        System.out.println("3. Violates Open/Closed Principle");
        System.out.println("4. Tight coupling to specific implementations");
        System.out.println("5. Hard to test (can't easily mock)");
    }
}

/**
 * PROBLEMS:
 * 
 * 1. Client directly depends on incompatible interfaces
 * 2. Must modify client to add new providers
 * 3. Violates Open/Closed Principle
 * 4. Tight coupling
 * 5. Hard to test and maintain
 */

