package com.intellect.principles.solid.interface.segregation;

/**
 * BAD EXAMPLE: Violating Interface Segregation Principle
 * 
 * Story: Fat interface forces clients to implement unused methods
 * 
 * Robot must implement eat() and sleep() even though it doesn't need them!
 */
public class BadExample {
    
    // ❌ BAD: Fat interface with many unrelated methods
    interface Worker {
        void work();
        void eat();    // Not all workers need this!
        void sleep();  // Not all workers need this!
    }
    
    // ✅ Human needs all methods - OK
    static class Human implements Worker {
        @Override
        public void work() {
            System.out.println("Human is working");
        }
        
        @Override
        public void eat() {
            System.out.println("Human is eating");
        }
        
        @Override
        public void sleep() {
            System.out.println("Human is sleeping");
        }
    }
    
    // ❌ PROBLEM: Robot forced to implement unused methods!
    static class Robot implements Worker {
        @Override
        public void work() {
            System.out.println("Robot is working");
        }
        
        // ❌ PROBLEM: Robot doesn't eat, but must implement!
        @Override
        public void eat() {
            // Empty implementation - violates ISP!
            throw new UnsupportedOperationException("Robots don't eat!");
        }
        
        // ❌ PROBLEM: Robot doesn't sleep, but must implement!
        @Override
        public void sleep() {
            // Empty implementation - violates ISP!
            throw new UnsupportedOperationException("Robots don't sleep!");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ ISP Violation:");
        System.out.println("Robot forced to implement eat() and sleep()");
        System.out.println("Even though it doesn't need them!");
        System.out.println("\nSolution: Split into smaller interfaces");
    }
}

/**
 * PROBLEM:
 * Fat interface forces clients to implement unused methods
 * Violates Interface Segregation Principle
 */

