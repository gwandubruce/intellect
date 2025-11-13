package com.intellect.designpatterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * BAD EXAMPLE: Exposing Internal Structure
 * 
 * Problem: Client directly accesses collection structure
 * 
 * Anti-patterns demonstrated:
 * - Exposing internal structure
 * - Tight coupling
 * - Hard to change collection structure
 * - No encapsulation
 */
public class BadExample {
    
    // ❌ BAD: Collection exposes internal structure
    static class TVChannels {
        // ❌ PROBLEM: Exposing internal List structure
        public List<String> channels;  // Should be private!
        
        public TVChannels() {
            this.channels = new ArrayList<>();
        }
        
        public void addChannel(String channel) {
            channels.add(channel);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Exposing Internal Structure ===");
        
        TVChannels tv = new TVChannels();
        tv.addChannel("CNN");
        tv.addChannel("BBC");
        tv.addChannel("ESPN");
        
        // ❌ BAD: Client directly accesses internal structure
        // ❌ PROBLEM: Client knows it's a List
        // ❌ PROBLEM: Can't change to Array, Tree, etc. without breaking client
        System.out.println("\n--- Browsing Channels (Direct Access) ---");
        for (int i = 0; i < tv.channels.size(); i++) {
            System.out.println("Now watching: " + tv.channels.get(i));
        }
        
        // ❌ PROBLEM: Client can modify internal structure
        tv.channels.clear();  // ❌ Shouldn't be allowed!
        tv.channels.add("Hacked Channel");  // ❌ Shouldn't be allowed!
        
        // ❌ PROBLEMS:
        // 1. Exposes internal structure - client knows it's a List
        // 2. Tight coupling - client depends on List implementation
        // 3. Hard to change - can't change to Array, Tree, etc.
        // 4. No encapsulation - client can modify internal structure
        // 5. Violates encapsulation principle
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Exposes Internal Structure: Client knows collection is a List
 * 2. Tight Coupling: Client depends on List implementation
 * 3. Hard to Change: Can't change collection structure without breaking client
 * 4. No Encapsulation: Client can modify internal structure
 * 5. Violates Encapsulation: Should hide implementation details
 * 
 * SOLUTION: Use Iterator Pattern to hide collection structure!
 */

