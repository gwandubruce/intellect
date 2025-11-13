package com.intellect.designpatterns.structural.decorator;

/**
 * SIMPLE EXAMPLE: Decorator Pattern
 * 
 * Story: Pizza with toppings - add features dynamically
 * 
 * Adds behavior without changing original structure
 */
public class SimpleExample {
    
    // Component interface
    interface Coffee {
        String getDescription();
        double getCost();
    }
    
    // Concrete component
    static class SimpleCoffee implements Coffee {
        @Override
        public String getDescription() {
            return "Simple Coffee";
        }
        
        @Override
        public double getCost() {
            return 2.0;
        }
    }
    
    // Base decorator
    abstract static class CoffeeDecorator implements Coffee {
        protected Coffee coffee;
        
        public CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription();
        }
        
        @Override
        public double getCost() {
            return coffee.getCost();
        }
    }
    
    // Concrete decorator 1: Milk
    static class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee coffee) {
            super(coffee);
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription() + ", Milk";
        }
        
        @Override
        public double getCost() {
            return coffee.getCost() + 0.5;
        }
    }
    
    // Concrete decorator 2: Sugar
    static class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee coffee) {
            super(coffee);
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription() + ", Sugar";
        }
        
        @Override
        public double getCost() {
            return coffee.getCost() + 0.2;
        }
    }
    
    // Concrete decorator 3: Whipped Cream
    static class WhippedCreamDecorator extends CoffeeDecorator {
        public WhippedCreamDecorator(Coffee coffee) {
            super(coffee);
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription() + ", Whipped Cream";
        }
        
        @Override
        public double getCost() {
            return coffee.getCost() + 0.7;
        }
    }
    
    public static void main(String[] args) {
        // Start with simple coffee
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " = $" + coffee.getCost());
        
        // Add milk
        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " = $" + coffee.getCost());
        
        // Add sugar
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " = $" + coffee.getCost());
        
        // Add whipped cream
        coffee = new WhippedCreamDecorator(coffee);
        System.out.println(coffee.getDescription() + " = $" + coffee.getCost());
        
        // Can combine decorators in any order!
        Coffee anotherCoffee = new WhippedCreamDecorator(
            new MilkDecorator(new SimpleCoffee())
        );
        System.out.println("\nAnother coffee: " + anotherCoffee.getDescription() + " = $" + anotherCoffee.getCost());
        
        System.out.println("\n✅ Decorator Benefits:");
        System.out.println("1. Add features dynamically");
        System.out.println("2. Combine decorators flexibly");
        System.out.println("3. Original component unchanged");
        System.out.println("4. Avoids subclass explosion");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Component defines interface
 * 2. Decorator wraps component
 * 3. Can stack multiple decorators
 * 4. Adds behavior without modifying original
 * 5. More flexible than inheritance
 */

