package com.intellect.designpatterns.creational.factory;

/**
 * SIMPLE EXAMPLE: Factory Pattern
 * 
 * Story: Restaurant Kitchen - You order "pizza", kitchen creates the right type
 * 
 * This demonstrates the basic factory pattern
 */
public class SimpleExample {
    
    // Product interface
    interface Food {
        void prepare();
        void serve();
    }
    
    // Concrete products
    static class Pizza implements Food {
        @Override
        public void prepare() {
            System.out.println("Preparing pizza: Dough, sauce, cheese, toppings...");
        }
        
        @Override
        public void serve() {
            System.out.println("Serving hot pizza!");
        }
    }
    
    static class Burger implements Food {
        @Override
        public void prepare() {
            System.out.println("Preparing burger: Bun, patty, lettuce, tomato...");
        }
        
        @Override
        public void serve() {
            System.out.println("Serving burger with fries!");
        }
    }
    
    static class Pasta implements Food {
        @Override
        public void prepare() {
            System.out.println("Preparing pasta: Boiling noodles, making sauce...");
        }
        
        @Override
        public void serve() {
            System.out.println("Serving pasta with parmesan!");
        }
    }
    
    // Factory class - creates objects based on input
    static class FoodFactory {
        // Factory method - creates appropriate Food object
        public static Food createFood(String type) {
            // Factory decides which object to create
            return switch (type.toLowerCase()) {
                case "pizza" -> new Pizza();
                case "burger" -> new Burger();
                case "pasta" -> new Pasta();
                default -> throw new IllegalArgumentException("Unknown food type: " + type);
            };
        }
    }
    
    public static void main(String[] args) {
        // Client code - doesn't know about concrete classes
        // Just orders by name, factory creates the right type
        
        Food food1 = FoodFactory.createFood("pizza");
        food1.prepare();
        food1.serve();
        
        System.out.println();
        
        Food food2 = FoodFactory.createFood("burger");
        food2.prepare();
        food2.serve();
        
        System.out.println();
        
        Food food3 = FoodFactory.createFood("pasta");
        food3.prepare();
        food3.serve();
        
        // ✅ Benefits:
        // 1. Client doesn't need to know concrete classes
        // 2. Object creation logic is centralized
        // 3. Easy to add new food types
        // 4. Decouples object creation from usage
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Decoupling: Client doesn't depend on concrete classes
 * 2. Centralized Creation: All object creation in one place
 * 3. Easy Extension: Add new types without changing client code
 * 4. Single Responsibility: Factory handles creation logic
 */

