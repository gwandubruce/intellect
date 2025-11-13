package com.intellect.designpatterns.structural.bridge;

/**
 * BAD EXAMPLE: Class Explosion (Without Bridge)
 * 
 * Problem: Creating a class for every combination leads to class explosion
 * 
 * Anti-patterns demonstrated:
 * - Class explosion (SamsungBasicRemote, SonyBasicRemote, SamsungAdvancedRemote, etc.)
 * - Tight coupling between abstraction and implementation
 * - Hard to extend (adding new device requires many new classes)
 * - Code duplication
 */
public class BadExample {
    
    // ❌ BAD: Without bridge, we need a class for every combination
    
    // Basic Remote for Samsung TV
    static class SamsungBasicRemote {
        private boolean on = false;
        private int channel = 1;
        private int volume = 10;
        
        public void turnOn() {
            this.on = true;
            System.out.println("Samsung TV: Turning ON (via Basic Remote)");
        }
        
        public void turnOff() {
            this.on = false;
            System.out.println("Samsung TV: Turning OFF (via Basic Remote)");
        }
        
        public void setChannel(int channel) {
            this.channel = channel;
            System.out.println("Samsung TV: Channel set to " + channel);
        }
        
        public void setVolume(int volume) {
            this.volume = volume;
            System.out.println("Samsung TV: Volume set to " + volume);
        }
    }
    
    // Basic Remote for Sony TV
    static class SonyBasicRemote {
        private boolean on = false;
        private int channel = 1;
        private int volume = 10;
        
        public void turnOn() {
            this.on = true;
            System.out.println("Sony TV: Power ON (via Basic Remote)");
        }
        
        public void turnOff() {
            this.on = false;
            System.out.println("Sony TV: Power OFF (via Basic Remote)");
        }
        
        public void setChannel(int channel) {
            this.channel = channel;
            System.out.println("Sony TV: Tuned to channel " + channel);
        }
        
        public void setVolume(int volume) {
            this.volume = volume;
            System.out.println("Sony TV: Volume adjusted to " + volume);
        }
    }
    
    // Advanced Remote for Samsung TV
    static class SamsungAdvancedRemote {
        private boolean on = false;
        private int channel = 1;
        private int volume = 10;
        
        public void turnOn() {
            this.on = true;
            System.out.println("Samsung TV: Turning ON (via Advanced Remote)");
        }
        
        public void turnOff() {
            this.on = false;
            System.out.println("Samsung TV: Turning OFF (via Advanced Remote)");
        }
        
        public void setChannel(int channel) {
            this.channel = channel;
            System.out.println("Samsung TV: Channel set to " + channel);
        }
        
        public void setVolume(int volume) {
            this.volume = volume;
            System.out.println("Samsung TV: Volume set to " + volume);
        }
        
        public void mute() {
            this.volume = 0;
            System.out.println("Samsung TV: Muted");
        }
    }
    
    // Advanced Remote for Sony TV
    static class SonyAdvancedRemote {
        private boolean on = false;
        private int channel = 1;
        private int volume = 10;
        
        public void turnOn() {
            this.on = true;
            System.out.println("Sony TV: Power ON (via Advanced Remote)");
        }
        
        public void turnOff() {
            this.on = false;
            System.out.println("Sony TV: Power OFF (via Advanced Remote)");
        }
        
        public void setChannel(int channel) {
            this.channel = channel;
            System.out.println("Sony TV: Tuned to channel " + channel);
        }
        
        public void setVolume(int volume) {
            this.volume = volume;
            System.out.println("Sony TV: Volume adjusted to " + volume);
        }
        
        public void mute() {
            this.volume = 0;
            System.out.println("Sony TV: Muted");
        }
    }
    
    // ❌ PROBLEM: What if we add LG TV?
    // Need: LGBasicRemote, LGAdvancedRemote
    // What if we add Smart Remote?
    // Need: SamsungSmartRemote, SonySmartRemote, LGSmartRemote
    // Class explosion! 2 remotes × 3 devices = 6 classes
    // 3 remotes × 3 devices = 9 classes
    // 3 remotes × 10 devices = 30 classes!
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Class Explosion ===");
        
        // ❌ PROBLEM: Need different class for each combination
        SamsungBasicRemote samsungBasic = new SamsungBasicRemote();
        samsungBasic.turnOn();
        samsungBasic.setChannel(5);
        
        SonyBasicRemote sonyBasic = new SonyBasicRemote();
        sonyBasic.turnOn();
        sonyBasic.setChannel(10);
        
        // ❌ PROBLEMS:
        // 1. Class explosion - need class for every combination
        // 2. Code duplication - similar code in each class
        // 3. Hard to extend - adding new device requires many new classes
        // 4. Tight coupling - abstraction and implementation bound together
        // 5. Maintenance nightmare - changes require updating many classes
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Class Explosion: Need class for every combination (2 remotes × 3 devices = 6 classes)
 * 2. Code Duplication: Similar code repeated in each class
 * 3. Hard to Extend: Adding new device requires creating many new classes
 * 4. Tight Coupling: Abstraction and implementation permanently bound
 * 5. Maintenance Nightmare: Changes require updating many classes
 * 
 * SOLUTION: Use Bridge Pattern to separate abstraction from implementation!
 */

