package com.intellect.designpatterns.structural.adapter;

import java.util.List;

/**
 * INTERMEDIATE EXAMPLE: Payment Gateway Adapter
 * 
 * Real-world scenario: Integrating multiple payment processors
 * Each has different interface, adapter makes them work together
 */
public class IntermediateExample {
    
    // Target interface - what our application expects
    interface PaymentProcessor {
        boolean processPayment(double amount, String currency);
        String getProviderName();
    }
    
    // Adaptee 1: PayPal SDK (incompatible interface)
    static class PayPalSDK {
        public boolean makePayment(double amountInDollars) {
            System.out.println("PayPal: Processing payment of $" + amountInDollars);
            // PayPal only accepts USD
            return true;
        }
        
        public String getPayPalStatus() {
            return "PayPal Ready";
        }
    }
    
    // Adaptee 2: Stripe SDK (different incompatible interface)
    static class StripeSDK {
        public boolean charge(int amountInCents, String currencyCode) {
            System.out.println("Stripe: Charging " + amountInCents + " " + currencyCode);
            return true;
        }
        
        public boolean isConnected() {
            return true;
        }
    }
    
    // Adapter 1: PayPal Adapter
    static class PayPalAdapter implements PaymentProcessor {
        private PayPalSDK paypal;
        
        public PayPalAdapter(PayPalSDK paypal) {
            this.paypal = paypal;
        }
        
        @Override
        public boolean processPayment(double amount, String currency) {
            // Adapt: Convert currency, call PayPal method
            if (!currency.equals("USD")) {
                System.out.println("Converting " + currency + " to USD");
                // Currency conversion logic here
            }
            return paypal.makePayment(amount);
        }
        
        @Override
        public String getProviderName() {
            return "PayPal";
        }
    }
    
    // Adapter 2: Stripe Adapter
    static class StripeAdapter implements PaymentProcessor {
        private StripeSDK stripe;
        
        public StripeAdapter(StripeSDK stripe) {
            this.stripe = stripe;
        }
        
        @Override
        public boolean processPayment(double amount, String currency) {
            // Adapt: Convert dollars to cents, call Stripe method
            int amountInCents = (int) (amount * 100);
            return stripe.charge(amountInCents, currency);
        }
        
        @Override
        public String getProviderName() {
            return "Stripe";
        }
    }
    
    // Client - works with unified PaymentProcessor interface
    static class PaymentService {
        private List<PaymentProcessor> processors;
        
        public PaymentService(List<PaymentProcessor> processors) {
            this.processors = processors;
        }
        
        public boolean processPayment(double amount, String currency, String preferredProvider) {
            for (PaymentProcessor processor : processors) {
                if (processor.getProviderName().equals(preferredProvider)) {
                    System.out.println("Using " + processor.getProviderName());
                    return processor.processPayment(amount, currency);
                }
            }
            // Fallback to first available
            if (!processors.isEmpty()) {
                return processors.get(0).processPayment(amount, currency);
            }
            return false;
        }
    }
    
    public static void main(String[] args) {
        // Create adapters for different payment providers
        PayPalAdapter paypalAdapter = new PayPalAdapter(new PayPalSDK());
        StripeAdapter stripeAdapter = new StripeAdapter(new StripeSDK());
        
        // Client uses unified interface
        PaymentService service = new PaymentService(List.of(paypalAdapter, stripeAdapter));
        
        // Works with any provider through adapter
        service.processPayment(100.0, "USD", "PayPal");
        service.processPayment(50.0, "EUR", "Stripe");
        
        System.out.println("\n✅ Real-World Benefits:");
        System.out.println("1. Easy to add new payment providers");
        System.out.println("2. Client code doesn't change");
        System.out.println("3. Each provider's SDK remains unchanged");
        System.out.println("4. Unified interface for all providers");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Integrates incompatible third-party libraries
 * 2. Client code works with unified interface
 * 3. Easy to add new adapters
 * 4. Existing SDKs remain unchanged
 */

