package com.intellect.designpatterns.creational.builder;

/**
 * SIMPLE EXAMPLE: Builder Pattern
 * 
 * Story: Building a Pizza - You want a pizza with specific toppings
 * Builder constructs it step by step: size → crust → sauce → cheese → toppings
 * You can customize each step, and final result is a complete, valid pizza
 * 
 * This demonstrates step-by-step object construction
 */
public class SimpleExample {
    
    // ========== PRODUCT CLASS ==========
    // The complex object we're building
    
    static class Pizza {
        private final String size;        // Required
        private final String crust;       // Required
        private final String sauce;       // Optional (default: tomato)
        private final boolean cheese;     // Optional (default: true)
        private final String[] toppings;  // Optional (default: empty)
        
        // Private constructor - only Builder can create Pizza
        private Pizza(Builder builder) {
            this.size = builder.size;
            this.crust = builder.crust;
            this.sauce = builder.sauce;
            this.cheese = builder.cheese;
            this.toppings = builder.toppings;
        }
        
        // Getters
        public String getSize() { return size; }
        public String getCrust() { return crust; }
        public String getSauce() { return sauce; }
        public boolean hasCheese() { return cheese; }
        public String[] getToppings() { return toppings; }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Pizza: ").append(size).append(" ").append(crust).append(" crust");
            if (sauce != null) sb.append(", ").append(sauce).append(" sauce");
            if (cheese) sb.append(", with cheese");
            if (toppings != null && toppings.length > 0) {
                sb.append(", toppings: ").append(String.join(", ", toppings));
            }
            return sb.toString();
        }
        
        // ========== BUILDER CLASS ==========
        // Handles step-by-step construction
        
        static class Builder {
            // Required parameters
            private String size;
            private String crust;
            
            // Optional parameters with defaults
            private String sauce = "tomato";
            private boolean cheese = true;
            private String[] toppings = new String[0];
            
            // Constructor for required parameters
            public Builder(String size, String crust) {
                this.size = size;
                this.crust = crust;
            }
            
            // Fluent interface methods for optional parameters
            public Builder sauce(String sauce) {
                this.sauce = sauce;
                return this;  // Return self for method chaining
            }
            
            public Builder cheese(boolean cheese) {
                this.cheese = cheese;
                return this;
            }
            
            public Builder toppings(String... toppings) {
                this.toppings = toppings;
                return this;
            }
            
            // Build method - creates the final object
            public Pizza build() {
                // Can add validation here
                if (size == null || crust == null) {
                    throw new IllegalStateException("Size and crust are required");
                }
                return new Pizza(this);
            }
        }
    }
    
    // ========== CLIENT CODE ==========
    // Uses builder to construct pizza step by step
    
    public static void main(String[] args) {
        // ✅ GOOD: Step-by-step construction, self-documenting
        System.out.println("=== Building Pizza with Builder ===");
        
        Pizza pizza1 = new Pizza.Builder("Large", "Thin")
            .sauce("marinara")
            .cheese(true)
            .toppings("pepperoni", "mushrooms", "olives")
            .build();
        
        System.out.println(pizza1);
        
        System.out.println("\n=== Another Pizza (Different Options) ===");
        
        Pizza pizza2 = new Pizza.Builder("Medium", "Thick")
            .sauce("alfredo")
            .cheese(false)
            .toppings("chicken", "spinach")
            .build();
        
        System.out.println(pizza2);
        
        System.out.println("\n=== Minimal Pizza (Only Required Fields) ===");
        
        Pizza pizza3 = new Pizza.Builder("Small", "Regular")
            .build();  // Uses defaults for optional fields
        
        System.out.println(pizza3);
        
        // ✅ Benefits:
        // 1. Self-documenting code (clear what each parameter means)
        // 2. Flexible (can set any combination of optional parameters)
        // 3. Immutable object (all fields final, set only in constructor)
        // 4. Easy to add new optional parameters
        // 5. Validation can be done in build() method
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Self-Documenting: Method names make code readable
 * 2. Flexible: Can set any combination of optional parameters
 * 3. Immutable: Object is immutable after construction
 * 4. Validation: Can validate in build() method
 * 5. Fluent Interface: Method chaining is elegant
 * 
 * USE WHEN:
 * - Object has many optional parameters
 * - Want to avoid telescoping constructors
 * - Construction process is complex
 * - Want immutable objects
 */

