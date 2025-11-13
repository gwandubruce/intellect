package com.intellect.designpatterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Iterator Pattern
 * 
 * Story: TV Channel Browser - Browse channels sequentially
 * Iterator provides sequential access without exposing collection structure
 * 
 * This demonstrates traversing collection without exposing structure
 */
public class SimpleExample {
    
    // ========== ITERATOR INTERFACE ==========
    interface Iterator<T> {
        boolean hasNext();
        T next();
    }
    
    // ========== COLLECTION INTERFACE ==========
    interface IterableCollection<T> {
        Iterator<T> createIterator();
    }
    
    // ========== CONCRETE ITERATOR ==========
    static class ChannelIterator implements Iterator<String> {
        private List<String> channels;
        private int position = 0;
        
        public ChannelIterator(List<String> channels) {
            this.channels = channels;
        }
        
        @Override
        public boolean hasNext() {
            return position < channels.size();
        }
        
        @Override
        public String next() {
            if (hasNext()) {
                return channels.get(position++);
            }
            return null;
        }
    }
    
    // ========== CONCRETE COLLECTION ==========
    static class TVChannels implements IterableCollection<String> {
        private List<String> channels;
        
        public TVChannels() {
            this.channels = new ArrayList<>();
        }
        
        public void addChannel(String channel) {
            channels.add(channel);
        }
        
        @Override
        public Iterator<String> createIterator() {
            return new ChannelIterator(channels);
        }
        
        // ✅ KEY: Collection structure hidden from client
        // Client doesn't know if it's List, Array, Tree, etc.
    }
    
    // ========== CLIENT CODE ==========
    // Uses iterator to traverse collection
    
    public static void main(String[] args) {
        System.out.println("=== Iterator Pattern: TV Channel Browser ===");
        
        // Create collection
        TVChannels tv = new TVChannels();
        tv.addChannel("CNN");
        tv.addChannel("BBC");
        tv.addChannel("ESPN");
        tv.addChannel("Discovery");
        tv.addChannel("HBO");
        
        // ✅ GOOD: Get iterator and traverse
        Iterator<String> iterator = tv.createIterator();
        
        System.out.println("\n--- Browsing Channels ---");
        while (iterator.hasNext()) {
            String channel = iterator.next();
            System.out.println("Now watching: " + channel);
        }
        
        // ✅ Benefits:
        // 1. Encapsulation - collection structure hidden
        // 2. Uniform interface - same iterator for different collections
        // 3. Multiple iterators - can have multiple iterators for same collection
        // 4. Easy to change - can change collection structure without affecting client
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Encapsulation: Collection structure hidden from client
 * 2. Uniform Interface: Same iterator interface for different collections
 * 3. Multiple Iterators: Can have multiple iterators for same collection
 * 4. Easy to Change: Can change collection structure without affecting client
 * 
 * USE WHEN:
 * - Want to traverse a collection
 * - Want to hide collection structure
 * - Want to support multiple traversal methods
 * - Want to provide uniform interface for different collections
 */

