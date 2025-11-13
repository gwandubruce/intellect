package com.intellect.designpatterns.creational.builder;

/**
 * BAD EXAMPLE: Telescoping Constructors
 * 
 * Problem: Too many constructor parameters, hard to read and maintain
 * 
 * Anti-patterns demonstrated:
 * - Telescoping constructors (multiple constructors with different parameters)
 * - Hard to remember parameter order
 * - Can't skip optional parameters easily
 * - Not self-documenting
 */
public class BadExample {
    
    static class Pizza {
        private String size;
        private String crust;
        private String sauce;
        private boolean cheese;
        private String[] toppings;
        
        // ❌ BAD: Telescoping constructors
        // Constructor 1: Only required
        public Pizza(String size, String crust) {
            this.size = size;
            this.crust = crust;
            this.sauce = "tomato";  // Default
            this.cheese = true;     // Default
            this.toppings = new String[0];
        }
        
        // Constructor 2: With sauce
        public Pizza(String size, String crust, String sauce) {
            this(size, crust);
            this.sauce = sauce;
        }
        
        // Constructor 3: With sauce and cheese
        public Pizza(String size, String crust, String sauce, boolean cheese) {
            this(size, crust, sauce);
            this.cheese = cheese;
        }
        
        // Constructor 4: With everything
        public Pizza(String size, String crust, String sauce, boolean cheese, String[] toppings) {
            this(size, crust, sauce, cheese);
            this.toppings = toppings;
        }
        
        // ❌ PROBLEM: What if I want size, crust, and toppings but default sauce and cheese?
        // Must use constructor 4 and pass all parameters, even defaults!
        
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
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Telescoping Constructors ===");
        
        // ❌ PROBLEM: Hard to remember parameter order
        // What does this mean? What's the 3rd parameter? 4th?
        Pizza pizza1 = new Pizza("Large", "Thin", "marinara", true, 
                                 new String[]{"pepperoni", "mushrooms"});
        System.out.println(pizza1);
        
        // ❌ PROBLEM: What if I want size, crust, toppings, but default sauce and cheese?
        // Must pass all parameters, including defaults!
        Pizza pizza2 = new Pizza("Medium", "Thick", "tomato", true, 
                                 new String[]{"chicken"});
        System.out.println(pizza2);
        
        // ❌ PROBLEM: Can't skip optional parameters in the middle
        // If I want size, crust, and toppings, I still need to pass sauce and cheese
        Pizza pizza3 = new Pizza("Small", "Regular", "tomato", true, 
                                 new String[]{"olives"});
        System.out.println(pizza3);
        
        // ❌ PROBLEMS:
        // 1. Hard to read - what do these parameters mean?
        // 2. Easy to make mistakes - wrong parameter order
        // 3. Can't skip optional parameters
        // 4. Not self-documenting
        // 5. Explosion of constructors as parameters grow
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Hard to Read: Parameter order is unclear
 * 2. Error-Prone: Easy to pass parameters in wrong order
 * 3. Inflexible: Can't skip optional parameters
 * 4. Constructor Explosion: Need many constructors for different combinations
 * 5. Not Self-Documenting: Must look at constructor signature to understand
 * 
 * SOLUTION: Use Builder Pattern!
 */

