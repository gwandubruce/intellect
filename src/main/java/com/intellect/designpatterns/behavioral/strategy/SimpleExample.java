package com.intellect.designpatterns.behavioral.strategy;

/**
 * SIMPLE EXAMPLE: Strategy Pattern
 * 
 * Story: Payment methods - different ways to pay, same action
 * 
 * Encapsulates algorithms and makes them interchangeable
 */
public class SimpleExample {
    
    // Strategy interface
    interface PaymentStrategy {
        void pay(double amount);
    }
    
    // Concrete strategy 1: Credit Card
    static class CreditCardStrategy implements PaymentStrategy {
        private String cardNumber;
        private String name;
        
        public CreditCardStrategy(String cardNumber, String name) {
            this.cardNumber = cardNumber;
            this.name = name;
        }
        
        @Override
        public void pay(double amount) {
            System.out.println("Paid $" + amount + " using Credit Card ending in " + 
                             cardNumber.substring(cardNumber.length() - 4));
        }
    }
    
    // Concrete strategy 2: PayPal
    static class PayPalStrategy implements PaymentStrategy {
        private String email;
        
        public PayPalStrategy(String email) {
            this.email = email;
        }
        
        @Override
        public void pay(double amount) {
            System.out.println("Paid $" + amount + " using PayPal account: " + email);
        }
    }
    
    // Concrete strategy 3: Bitcoin
    static class BitcoinStrategy implements PaymentStrategy {
        private String walletAddress;
        
        public BitcoinStrategy(String walletAddress) {
            this.walletAddress = walletAddress;
        }
        
        @Override
        public void pay(double amount) {
            System.out.println("Paid $" + amount + " using Bitcoin wallet: " + 
                             walletAddress.substring(0, 10) + "...");
        }
    }
    
    // Context - uses strategy
    static class ShoppingCart {
        private PaymentStrategy paymentStrategy;
        
        public void setPaymentStrategy(PaymentStrategy strategy) {
            this.paymentStrategy = strategy;
        }
        
        public void checkout(double amount) {
            if (paymentStrategy == null) {
                throw new IllegalStateException("Payment strategy not set");
            }
            paymentStrategy.pay(amount);
        }
    }
    
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        
        // Can switch strategies at runtime
        cart.setPaymentStrategy(new CreditCardStrategy("1234567890123456", "John Doe"));
        cart.checkout(100.0);
        
        cart.setPaymentStrategy(new PayPalStrategy("john@example.com"));
        cart.checkout(50.0);
        
        cart.setPaymentStrategy(new BitcoinStrategy("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa"));
        cart.checkout(25.0);
        
        System.out.println("\n✅ Strategy Benefits:");
        System.out.println("1. Algorithms are interchangeable");
        System.out.println("2. Can switch strategies at runtime");
        System.out.println("3. Avoids if/else or switch statements");
        System.out.println("4. Easy to add new strategies");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Strategy interface defines algorithm family
 * 2. Concrete strategies implement algorithms
 * 3. Context uses strategy interface
 * 4. Can switch strategies at runtime
 * 5. Avoids conditional logic
 */

