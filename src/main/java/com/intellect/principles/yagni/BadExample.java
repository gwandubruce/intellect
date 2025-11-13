package com.intellect.principles.yagni;

import java.util.*;

/**
 * BAD EXAMPLE: Violating YAGNI Principle
 * 
 * Story: Building features "just in case" we might need them
 * 
 * Over-engineering for future requirements that may never come
 */
public class BadExample {
    
    // ❌ BAD: Over-engineered for future requirements
    static class User {
        private String name;
        private String email;
        private String phone;      // ❌ Not needed yet!
        private String address;    // ❌ Not needed yet!
        private Date birthDate;    // ❌ Not needed yet!
        private List<String> tags; // ❌ Not needed yet!
        private Map<String, String> metadata; // ❌ Not needed yet!
        
        // ❌ PROBLEM: Building for requirements we don't have!
        public User(String name, String email, String phone, String address, 
                   Date birthDate, List<String> tags, Map<String, String> metadata) {
            this.name = name;
            this.email = email;
            this.phone = phone;
            this.address = address;
            this.birthDate = birthDate;
            this.tags = tags;
            this.metadata = metadata;
        }
        
        // Many methods for features we don't need yet
        public void addTag(String tag) { }
        public void removeTag(String tag) { }
        public void setMetadata(String key, String value) { }
        // ... many more methods
    }
    
    public static void main(String[] args) {
        System.out.println("❌ YAGNI Violation:");
        System.out.println("Building features we don't need yet");
        System.out.println("Wastes time and adds complexity");
    }
}

