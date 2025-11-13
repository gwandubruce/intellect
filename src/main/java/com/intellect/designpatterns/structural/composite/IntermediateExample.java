package com.intellect.designpatterns.structural.composite;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Composite Pattern with Organization Hierarchy
 * 
 * Real-world scenario: Company organization chart
 * - Employees and departments treated uniformly
 * - Departments can contain employees and sub-departments
 * - Operations work on both (calculate salary, get headcount)
 * 
 * This demonstrates composite in a production scenario
 */
public class IntermediateExample {
    
    // Component interface
    interface OrganizationComponent {
        String getName();
        double getSalary();
        int getHeadcount();
        void display(String indent);
        void add(OrganizationComponent component);
        void remove(OrganizationComponent component);
    }
    
    // Leaf - Employee
    static class Employee implements OrganizationComponent {
        private String name;
        private double salary;
        private String role;
        
        public Employee(String name, double salary, String role) {
            this.name = name;
            this.salary = salary;
            this.role = role;
        }
        
        @Override
        public String getName() {
            return name;
        }
        
        @Override
        public double getSalary() {
            return salary;  // Employee salary
        }
        
        @Override
        public int getHeadcount() {
            return 1;  // One employee
        }
        
        @Override
        public void display(String indent) {
            System.out.println(indent + "👤 " + name + " (" + role + ") - $" + salary);
        }
        
        @Override
        public void add(OrganizationComponent component) {
            throw new UnsupportedOperationException("Cannot add to employee");
        }
        
        @Override
        public void remove(OrganizationComponent component) {
            throw new UnsupportedOperationException("Cannot remove from employee");
        }
    }
    
    // Composite - Department
    static class Department implements OrganizationComponent {
        private String name;
        private List<OrganizationComponent> children;
        
        public Department(String name) {
            this.name = name;
            this.children = new ArrayList<>();
        }
        
        @Override
        public String getName() {
            return name;
        }
        
        @Override
        public double getSalary() {
            // ✅ Recursive calculation
            return children.stream()
                .mapToDouble(OrganizationComponent::getSalary)
                .sum();
        }
        
        @Override
        public int getHeadcount() {
            // ✅ Recursive calculation
            return children.stream()
                .mapToInt(OrganizationComponent::getHeadcount)
                .sum();
        }
        
        @Override
        public void display(String indent) {
            System.out.println(indent + "📁 " + name + " (Salary: $" + getSalary() + ", Headcount: " + getHeadcount() + ")");
            // ✅ Recursive display
            for (OrganizationComponent child : children) {
                child.display(indent + "  ");
            }
        }
        
        @Override
        public void add(OrganizationComponent component) {
            children.add(component);
        }
        
        @Override
        public void remove(OrganizationComponent component) {
            children.remove(component);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Composite: Organization Chart ===");
        
        // Create organization structure
        Department engineering = new Department("Engineering");
        engineering.add(new Employee("Alice", 100000, "Senior Engineer"));
        engineering.add(new Employee("Bob", 80000, "Engineer"));
        
        Department qa = new Department("QA");
        qa.add(new Employee("Charlie", 70000, "QA Engineer"));
        
        Department product = new Department("Product");
        product.add(new Employee("Diana", 120000, "Product Manager"));
        
        Department tech = new Department("Technology");
        tech.add(engineering);
        tech.add(qa);
        
        Department company = new Department("Company");
        company.add(tech);
        company.add(product);
        
        // ✅ Uniform interface - same operations on all components
        System.out.println("\n--- Organization Structure ---");
        company.display("");
        
        System.out.println("\n--- Department Statistics ---");
        System.out.println("Engineering salary: $" + engineering.getSalary());
        System.out.println("Engineering headcount: " + engineering.getHeadcount());
        System.out.println("Company total salary: $" + company.getSalary());
        System.out.println("Company total headcount: " + company.getHeadcount());
        
        // ✅ Benefits:
        // 1. Uniform interface - same operations on leaf and composite
        // 2. Recursive composition - departments contain departments
        // 3. Client simplicity - doesn't need to know if it's employee or department
        // 4. Easy to add new component types
    }
}

