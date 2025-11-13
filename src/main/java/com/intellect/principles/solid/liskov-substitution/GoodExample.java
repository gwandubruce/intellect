package com.intellect.principles.solid.liskov.substitution;

/**
 * GOOD EXAMPLE: Liskov Substitution Principle Applied
 * 
 * Story: Child classes can be substituted for parent without breaking functionality
 * 
 * Any child class should work anywhere parent is used
 */
public class GoodExample {
    
    // ✅ GOOD: Base interface - defines contract
    interface Bird {
        void eat();
    }
    
    // ✅ GOOD: Flying birds implement flying interface
    interface FlyingBird extends Bird {
        void fly();
    }
    
    // ✅ GOOD: Sparrow can fly - implements FlyingBird
    static class Sparrow implements FlyingBird {
        @Override
        public void eat() {
            System.out.println("Sparrow is eating");
        }
        
        @Override
        public void fly() {
            System.out.println("Sparrow is flying");
        }
    }
    
    // ✅ GOOD: Penguin doesn't fly - only implements Bird
    static class Penguin implements Bird {
        @Override
        public void eat() {
            System.out.println("Penguin is eating");
        }
    }
    
    // ✅ GOOD: Can substitute any Bird
    static class BirdFeeder {
        public void feedBird(Bird bird) {
            bird.eat();  // Works with any Bird implementation
        }
    }
    
    // ✅ GOOD: Can substitute any FlyingBird
    static class BirdFlyer {
        public void makeBirdFly(FlyingBird bird) {
            bird.fly();  // Works with any FlyingBird implementation
        }
    }
    
    public static void main(String[] args) {
        BirdFeeder feeder = new BirdFeeder();
        
        // ✅ Can substitute Sparrow for Bird
        Bird sparrow = new Sparrow();
        feeder.feedBird(sparrow);  // Works!
        
        // ✅ Can substitute Penguin for Bird
        Bird penguin = new Penguin();
        feeder.feedBird(penguin);  // Works!
        
        // ✅ LSP: Any Bird can be substituted without breaking functionality
        System.out.println("\n✅ LSP Benefits:");
        System.out.println("1. Child classes can replace parent");
        System.out.println("2. No breaking changes");
        System.out.println("3. Polymorphism works correctly");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Child must honor parent's contract
 * 2. Can substitute child for parent
 * 3. No breaking changes
 * 4. Polymorphism works correctly
 */

