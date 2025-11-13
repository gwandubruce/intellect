package com.intellect.designpatterns.structural.facade;

/**
 * BAD EXAMPLE: Not Using Facade Pattern
 * 
 * Problem: Client must know about all subsystems
 */
public class BadExample {
    
    // ❌ BAD: Client directly uses all subsystems
    static class Client {
        private Kitchen kitchen;
        private Housekeeping housekeeping;
        private Maintenance maintenance;
        
        public Client() {
            // ❌ PROBLEM: Client must create and know about all subsystems
            this.kitchen = new Kitchen();
            this.housekeeping = new Housekeeping();
            this.maintenance = new Maintenance();
        }
        
        // ❌ PROBLEM: Client must orchestrate complex interactions
        public void orderFood(String food) {
            kitchen.prepareFood(food);
            kitchen.cookFood(food);
            kitchen.plateFood(food);
            // Client knows too much about how food is prepared!
        }
        
        public void serviceRoom(int roomNumber) {
            housekeeping.cleanRoom(roomNumber);
            housekeeping.provideTowels(roomNumber);
            housekeeping.makeBed(roomNumber);
            // Client knows too much about room service!
        }
    }
    
    // Subsystems (same as before)
    static class Kitchen {
        public void prepareFood(String order) { }
        public void cookFood(String order) { }
        public void plateFood(String order) { }
    }
    
    static class Housekeeping {
        public void cleanRoom(int roomNumber) { }
        public void provideTowels(int roomNumber) { }
        public void makeBed(int roomNumber) { }
    }
    
    static class Maintenance {
        public void fixAC(int roomNumber) { }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Problems without Facade:");
        System.out.println("1. Client knows about all subsystems");
        System.out.println("2. Client must orchestrate complex interactions");
        System.out.println("3. Tight coupling to subsystems");
        System.out.println("4. Hard to change subsystem without affecting client");
    }
}

/**
 * SOLUTION:
 * Use Facade - client uses simple interface
 * Facade handles subsystem interactions
 */

