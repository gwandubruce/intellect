package com.intellect.principles.solid.interface.segregation;

/**
 * GOOD EXAMPLE: Interface Segregation Principle Applied
 * 
 * Story: Small, focused interfaces - clients only depend on what they need
 * 
 * Don't force clients to implement methods they don't use
 */
public class GoodExample {
    
    // ✅ GOOD: Small, focused interfaces
    interface Workable {
        void work();
    }
    
    interface Eatable {
        void eat();
    }
    
    interface Sleepable {
        void sleep();
    }
    
    // ✅ GOOD: Human implements all interfaces (needs all)
    static class Human implements Workable, Eatable, Sleepable {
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
    
    // ✅ GOOD: Robot only implements Workable (doesn't need eat/sleep)
    static class Robot implements Workable {
        @Override
        public void work() {
            System.out.println("Robot is working");
        }
        // Doesn't need to implement eat() or sleep()
    }
    
    // ✅ GOOD: Client only depends on what it needs
    static class WorkManager {
        public void manageWork(Workable worker) {
            worker.work();  // Only needs work() method
        }
    }
    
    public static void main(String[] args) {
        WorkManager manager = new WorkManager();
        
        // Both work, but Robot doesn't need to implement unused methods
        manager.manageWork(new Human());
        manager.manageWork(new Robot());
        
        System.out.println("\n✅ ISP Benefits:");
        System.out.println("1. Clients only depend on methods they use");
        System.out.println("2. No forced implementation of unused methods");
        System.out.println("3. Small, focused interfaces");
        System.out.println("4. Better flexibility");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Clients only depend on what they need
 * 2. No forced implementation of unused methods
 * 3. Small, focused interfaces
 * 4. Better maintainability
 */

