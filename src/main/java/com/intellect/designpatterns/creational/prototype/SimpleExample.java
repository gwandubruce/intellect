package com.intellect.designpatterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Prototype Pattern
 * 
 * Story: Resume Template - You have a perfect resume template
 * Instead of creating a new resume from scratch, you clone the template
 * You customize the clone (change name, experience, skills)
 * Original template remains unchanged
 * 
 * This demonstrates cloning objects instead of creating from scratch
 */
public class SimpleExample {
    
    // ========== PROTOTYPE INTERFACE ==========
    // Must implement cloneable for cloning
    
    interface Resume extends Cloneable {
        Resume clone() throws CloneNotSupportedException;
        void setPersonalInfo(String name, String email);
        void addExperience(String experience);
        void addSkill(String skill);
        void display();
    }
    
    // ========== CONCRETE PROTOTYPE ==========
    // The object we want to clone
    
    static class ResumeTemplate implements Resume {
        private String name;
        private String email;
        private List<String> experiences;
        private List<String> skills;
        
        // Constructor - creates template
        public ResumeTemplate() {
            this.experiences = new ArrayList<>();
            this.skills = new ArrayList<>();
        }
        
        // Set personal info
        @Override
        public void setPersonalInfo(String name, String email) {
            this.name = name;
            this.email = email;
        }
        
        // Add experience
        @Override
        public void addExperience(String experience) {
            this.experiences.add(experience);
        }
        
        // Add skill
        @Override
        public void addSkill(String skill) {
            this.skills.add(skill);
        }
        
        // Display resume
        @Override
        public void display() {
            System.out.println("=== Resume ===");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("\nExperience:");
            for (String exp : experiences) {
                System.out.println("  - " + exp);
            }
            System.out.println("\nSkills:");
            for (String skill : skills) {
                System.out.println("  - " + skill);
            }
            System.out.println();
        }
        
        // ✅ KEY METHOD: Clone the object
        @Override
        public Resume clone() throws CloneNotSupportedException {
            // Deep copy - create new object with copied data
            ResumeTemplate cloned = (ResumeTemplate) super.clone();
            
            // Deep copy lists (important!)
            cloned.experiences = new ArrayList<>(this.experiences);
            cloned.skills = new ArrayList<>(this.skills);
            
            return cloned;
        }
    }
    
    // ========== CLIENT CODE ==========
    // Uses prototype to create new objects by cloning
    
    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("=== Creating Resume Template ===");
        
        // Create template (expensive operation - might involve database queries, etc.)
        ResumeTemplate template = new ResumeTemplate();
        template.setPersonalInfo("John Doe", "john@example.com");
        template.addExperience("Software Engineer at Tech Corp (2020-2023)");
        template.addExperience("Junior Developer at Startup Inc (2018-2020)");
        template.addSkill("Java");
        template.addSkill("Spring Boot");
        template.addSkill("MySQL");
        
        System.out.println("Original Template:");
        template.display();
        
        System.out.println("=== Cloning Template for Different Applications ===");
        
        // ✅ GOOD: Clone template instead of creating from scratch
        // Much faster than creating new object and setting all fields
        
        // Clone 1: For Software Engineer position
        Resume resume1 = template.clone();
        resume1.setPersonalInfo("John Doe", "john.doe@email.com");
        resume1.addExperience("Led team of 5 developers");
        resume1.addSkill("Leadership");
        
        System.out.println("Resume 1 (Software Engineer Application):");
        resume1.display();
        
        // Clone 2: For Senior Engineer position
        Resume resume2 = template.clone();
        resume2.setPersonalInfo("John Doe", "j.doe@email.com");
        resume2.addExperience("Architected microservices system");
        resume2.addSkill("System Design");
        resume2.addSkill("Kubernetes");
        
        System.out.println("Resume 2 (Senior Engineer Application):");
        resume2.display();
        
        // Original template is unchanged
        System.out.println("Original Template (unchanged):");
        template.display();
        
        // ✅ Benefits:
        // 1. Faster than creating from scratch
        // 2. Preserves template structure
        // 3. Easy to customize clones
        // 4. Original remains unchanged
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Performance: Cloning is faster than creating from scratch
 * 2. Template Preservation: Original template remains unchanged
 * 3. Flexibility: Easy to customize clones
 * 4. Avoids Subclassing: Don't need classes for each variation
 * 
 * USE WHEN:
 * - Object creation is expensive
 * - Want to avoid subclassing
 * - Objects have many configurations
 * - Need to create objects at runtime
 */

