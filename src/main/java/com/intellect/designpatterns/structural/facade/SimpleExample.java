package com.intellect.designpatterns.structural.facade;

/**
 * SIMPLE EXAMPLE: Facade Pattern
 * 
 * Story: Hotel reception - simple interface to complex hotel services
 * 
 * Provides simplified interface to complex subsystem
 */
public class SimpleExample {
    
    // Complex subsystem 1: Kitchen
    static class Kitchen {
        public void prepareFood(String order) {
            System.out.println("Kitchen: Preparing " + order);
        }
        
        public void cookFood(String order) {
            System.out.println("Kitchen: Cooking " + order);
        }
        
        public void plateFood(String order) {
            System.out.println("Kitchen: Plating " + order);
        }
    }
    
    // Complex subsystem 2: Housekeeping
    static class Housekeeping {
        public void cleanRoom(int roomNumber) {
            System.out.println("Housekeeping: Cleaning room " + roomNumber);
        }
        
        public void provideTowels(int roomNumber) {
            System.out.println("Housekeeping: Providing towels to room " + roomNumber);
        }
        
        public void makeBed(int roomNumber) {
            System.out.println("Housekeeping: Making bed in room " + roomNumber);
        }
    }
    
    // Complex subsystem 3: Maintenance
    static class Maintenance {
        public void fixAC(int roomNumber) {
            System.out.println("Maintenance: Fixing AC in room " + roomNumber);
        }
        
        public void fixPlumbing(int roomNumber) {
            System.out.println("Maintenance: Fixing plumbing in room " + roomNumber);
        }
        
        public void checkElectrical(int roomNumber) {
            System.out.println("Maintenance: Checking electrical in room " + roomNumber);
        }
    }
    
    // Facade - simple interface to complex subsystems
    static class HotelReception {
        private Kitchen kitchen;
        private Housekeeping housekeeping;
        private Maintenance maintenance;
        
        public HotelReception() {
            this.kitchen = new Kitchen();
            this.housekeeping = new Housekeeping();
            this.maintenance = new Maintenance();
        }
        
        // Simple method hides complex subsystem interactions
        public void orderFood(String food) {
            System.out.println("Reception: Processing food order...");
            kitchen.prepareFood(food);
            kitchen.cookFood(food);
            kitchen.plateFood(food);
            System.out.println("Reception: Food order complete!");
        }
        
        // Simple method for room service
        public void serviceRoom(int roomNumber) {
            System.out.println("Reception: Servicing room " + roomNumber + "...");
            housekeeping.cleanRoom(roomNumber);
            housekeeping.provideTowels(roomNumber);
            housekeeping.makeBed(roomNumber);
            System.out.println("Reception: Room service complete!");
        }
        
        // Simple method for maintenance request
        public void requestMaintenance(int roomNumber, String issue) {
            System.out.println("Reception: Processing maintenance request...");
            if (issue.equals("AC")) {
                maintenance.fixAC(roomNumber);
            } else if (issue.equals("Plumbing")) {
                maintenance.fixPlumbing(roomNumber);
            } else {
                maintenance.checkElectrical(roomNumber);
            }
            System.out.println("Reception: Maintenance request handled!");
        }
    }
    
    // Client - uses simple facade interface
    public static void main(String[] args) {
        HotelReception reception = new HotelReception();
        
        // Client doesn't need to know about Kitchen, Housekeeping, Maintenance
        // Just uses simple reception interface
        
        reception.orderFood("Pizza");
        System.out.println();
        
        reception.serviceRoom(101);
        System.out.println();
        
        reception.requestMaintenance(102, "AC");
        
        System.out.println("\n✅ Facade Benefits:");
        System.out.println("1. Simple interface to complex system");
        System.out.println("2. Client doesn't need to know subsystems");
        System.out.println("3. Easy to use");
        System.out.println("4. Decouples client from subsystem");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Facade provides simple interface
 * 2. Hides complex subsystem
 * 3. Client uses facade, not subsystems directly
 * 4. Easier to use and understand
 */

