package com.intellect.designpatterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * BAD EXAMPLE: Creating Objects from Scratch
 * 
 * Problem: Creating new objects from scratch is expensive and error-prone
 * 
 * Anti-patterns demonstrated:
 * - Creating objects from scratch every time
 * - Duplicating initialization code
 * - No template to preserve
 * - Expensive operations repeated
 */
public class BadExample {
    
    static class Resume {
        private String name;
        private String email;
        private List<String> experiences;
        private List<String> skills;
        
        // Constructor - creates from scratch
        public Resume() {
            this.experiences = new ArrayList<>();
            this.skills = new ArrayList<>();
        }
        
        public void setPersonalInfo(String name, String email) {
            this.name = name;
            this.email = email;
        }
        
        public void addExperience(String experience) {
            this.experiences.add(experience);
        }
        
        public void addSkill(String skill) {
            this.skills.add(skill);
        }
        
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
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Creating from Scratch ===");
        
        // ❌ BAD: Creating from scratch every time
        // Must repeat all initialization code
        
        // Resume 1: For Software Engineer position
        Resume resume1 = new Resume();
        resume1.setPersonalInfo("John Doe", "john@example.com");
        // ❌ PROBLEM: Must add all common experiences and skills again
        resume1.addExperience("Software Engineer at Tech Corp (2020-2023)");
        resume1.addExperience("Junior Developer at Startup Inc (2018-2020)");
        resume1.addSkill("Java");
        resume1.addSkill("Spring Boot");
        resume1.addSkill("MySQL");
        resume1.addExperience("Led team of 5 developers");
        resume1.addSkill("Leadership");
        
        System.out.println("Resume 1:");
        resume1.display();
        
        // Resume 2: For Senior Engineer position
        Resume resume2 = new Resume();
        resume2.setPersonalInfo("John Doe", "j.doe@email.com");
        // ❌ PROBLEM: Duplicating all common data
        resume2.addExperience("Software Engineer at Tech Corp (2020-2023)");
        resume2.addExperience("Junior Developer at Startup Inc (2018-2020)");
        resume2.addSkill("Java");
        resume2.addSkill("Spring Boot");
        resume2.addSkill("MySQL");
        resume2.addExperience("Architected microservices system");
        resume2.addSkill("System Design");
        resume2.addSkill("Kubernetes");
        
        System.out.println("Resume 2:");
        resume2.display();
        
        // ❌ PROBLEMS:
        // 1. Code duplication - same initialization repeated
        // 2. Error-prone - easy to forget common data
        // 3. Expensive - if initialization involves database queries, repeated
        // 4. No template - can't preserve common structure
        // 5. Hard to maintain - changes require updating all places
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Code Duplication: Same initialization code repeated
 * 2. Error-Prone: Easy to forget common data or make mistakes
 * 3. Expensive: If initialization involves expensive operations, they're repeated
 * 4. No Template: Can't preserve common structure
 * 5. Hard to Maintain: Changes require updating all creation points
 * 
 * SOLUTION: Use Prototype Pattern to clone existing objects!
 */

