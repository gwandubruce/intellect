package com.intellect.designpatterns.structural.bridge;

/**
 * SIMPLE EXAMPLE: Bridge Pattern
 * 
 * Story: Universal Remote Control - Remote (abstraction) works with different devices (implementation)
 * TV Remote, Radio Remote (different abstractions)
 * Samsung TV, Sony TV, LG TV (different implementations)
 * Abstraction and implementation vary independently
 * 
 * This demonstrates separating abstraction from implementation
 */
public class SimpleExample {
    
    // ========== IMPLEMENTATION INTERFACE ==========
    // The "device" that remote controls
    // This is the implementation hierarchy
    
    interface Device {
        void turnOn();
        void turnOff();
        void setChannel(int channel);
        void setVolume(int volume);
        boolean isOn();
        int getChannel();
        int getVolume();
    }
    
    // ========== CONCRETE IMPLEMENTATIONS ==========
    // Different brands of devices
    
    static class SamsungTV implements Device {
        private boolean on = false;
        private int channel = 1;
        private int volume = 10;
        
        @Override
        public void turnOn() {
            this.on = true;
            System.out.println("Samsung TV: Turning ON");
        }
        
        @Override
        public void turnOff() {
            this.on = false;
            System.out.println("Samsung TV: Turning OFF");
        }
        
        @Override
        public void setChannel(int channel) {
            this.channel = channel;
            System.out.println("Samsung TV: Channel set to " + channel);
        }
        
        @Override
        public void setVolume(int volume) {
            this.volume = volume;
            System.out.println("Samsung TV: Volume set to " + volume);
        }
        
        @Override
        public boolean isOn() {
            return on;
        }
        
        @Override
        public int getChannel() {
            return channel;
        }
        
        @Override
        public int getVolume() {
            return volume;
        }
    }
    
    static class SonyTV implements Device {
        private boolean on = false;
        private int channel = 1;
        private int volume = 10;
        
        @Override
        public void turnOn() {
            this.on = true;
            System.out.println("Sony TV: Power ON");
        }
        
        @Override
        public void turnOff() {
            this.on = false;
            System.out.println("Sony TV: Power OFF");
        }
        
        @Override
        public void setChannel(int channel) {
            this.channel = channel;
            System.out.println("Sony TV: Tuned to channel " + channel);
        }
        
        @Override
        public void setVolume(int volume) {
            this.volume = volume;
            System.out.println("Sony TV: Volume adjusted to " + volume);
        }
        
        @Override
        public boolean isOn() {
            return on;
        }
        
        @Override
        public int getChannel() {
            return channel;
        }
        
        @Override
        public int getVolume() {
            return volume;
        }
    }
    
    // ========== ABSTRACTION ==========
    // The "remote control" - uses device through bridge
    // This is the abstraction hierarchy
    
    abstract static class RemoteControl {
        // ✅ BRIDGE: Reference to implementation
        protected Device device;
        
        public RemoteControl(Device device) {
            this.device = device;
        }
        
        public void turnOn() {
            device.turnOn();
        }
        
        public void turnOff() {
            device.turnOff();
        }
        
        public void setChannel(int channel) {
            device.setChannel(channel);
        }
        
        public void setVolume(int volume) {
            device.setVolume(volume);
        }
        
        // Abstract method - different remotes can have different features
        abstract void specialFeature();
    }
    
    // ========== REFINED ABSTRACTION ==========
    // Different types of remotes
    
    static class BasicRemote extends RemoteControl {
        public BasicRemote(Device device) {
            super(device);
        }
        
        @Override
        void specialFeature() {
            System.out.println("Basic Remote: No special features");
        }
    }
    
    static class AdvancedRemote extends RemoteControl {
        public AdvancedRemote(Device device) {
            super(device);
        }
        
        @Override
        void specialFeature() {
            System.out.println("Advanced Remote: Mute feature activated");
            device.setVolume(0);
        }
        
        // Additional feature specific to advanced remote
        public void mute() {
            device.setVolume(0);
            System.out.println("Device muted");
        }
    }
    
    // ========== CLIENT CODE ==========
    // Can combine any abstraction with any implementation
    
    public static void main(String[] args) {
        System.out.println("=== Bridge Pattern: Remote Control ===");
        
        // ✅ GOOD: Any remote can work with any device
        // Abstraction and implementation vary independently
        
        // Basic remote with Samsung TV
        System.out.println("\n--- Basic Remote + Samsung TV ---");
        Device samsung = new SamsungTV();
        RemoteControl basicRemote1 = new BasicRemote(samsung);
        basicRemote1.turnOn();
        basicRemote1.setChannel(5);
        basicRemote1.setVolume(20);
        
        // Advanced remote with Samsung TV
        System.out.println("\n--- Advanced Remote + Samsung TV ---");
        RemoteControl advancedRemote1 = new AdvancedRemote(samsung);
        advancedRemote1.turnOn();
        advancedRemote1.specialFeature();
        
        // Basic remote with Sony TV
        System.out.println("\n--- Basic Remote + Sony TV ---");
        Device sony = new SonyTV();
        RemoteControl basicRemote2 = new BasicRemote(sony);
        basicRemote2.turnOn();
        basicRemote2.setChannel(10);
        
        // Advanced remote with Sony TV
        System.out.println("\n--- Advanced Remote + Sony TV ---");
        RemoteControl advancedRemote2 = new AdvancedRemote(sony);
        advancedRemote2.turnOn();
        advancedRemote2.specialFeature();
        
        // ✅ Benefits:
        // 1. Abstraction and implementation vary independently
        // 2. No class explosion (don't need SamsungBasicRemote, SonyBasicRemote, etc.)
        // 3. Easy to add new remotes or new devices
        // 4. Implementation details hidden from client
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Decoupling: Abstraction and implementation vary independently
 * 2. No Class Explosion: Don't need class for every combination
 * 3. Extensibility: Easy to add new abstractions or implementations
 * 4. Hiding Details: Implementation details hidden from client
 * 
 * USE WHEN:
 * - Want to avoid permanent binding between abstraction and implementation
 * - Both abstraction and implementation should be extensible
 * - Have "class explosion" problem
 * - Want to hide implementation details
 */

