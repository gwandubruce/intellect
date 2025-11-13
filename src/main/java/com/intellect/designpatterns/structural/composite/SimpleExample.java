package com.intellect.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Composite Pattern
 * 
 * Story: File System - Files and folders are treated the same way
 * Folder can contain files AND other folders
 * You can perform operations on both (delete, get size)
 * Client doesn't need to know if it's a file or folder
 * 
 * This demonstrates treating individual and group uniformly
 */
public class SimpleExample {
    
    // ========== COMPONENT INTERFACE ==========
    // Common interface for both leaf and composite
    
    interface FileSystemComponent {
        String getName();
        int getSize();
        void display(String indent);
    }
    
    // ========== LEAF (File) ==========
    // Represents individual object (cannot have children)
    
    static class File implements FileSystemComponent {
        private String name;
        private int size;
        
        public File(String name, int size) {
            this.name = name;
            this.size = size;
        }
        
        @Override
        public String getName() {
            return name;
        }
        
        @Override
        public int getSize() {
            return size;  // File size is just its own size
        }
        
        @Override
        public void display(String indent) {
            System.out.println(indent + "📄 " + name + " (" + size + " bytes)");
        }
    }
    
    // ========== COMPOSITE (Folder) ==========
    // Represents group of components (can have children)
    
    static class Folder implements FileSystemComponent {
        private String name;
        private List<FileSystemComponent> children;
        
        public Folder(String name) {
            this.name = name;
            this.children = new ArrayList<>();
        }
        
        // ✅ KEY: Can add both files and folders
        public void add(FileSystemComponent component) {
            children.add(component);
        }
        
        public void remove(FileSystemComponent component) {
            children.remove(component);
        }
        
        @Override
        public String getName() {
            return name;
        }
        
        @Override
        public int getSize() {
            // ✅ KEY: Composite calculates size recursively
            int totalSize = 0;
            for (FileSystemComponent child : children) {
                totalSize += child.getSize();  // Recursive call
            }
            return totalSize;
        }
        
        @Override
        public void display(String indent) {
            System.out.println(indent + "📁 " + name + " (" + getSize() + " bytes)");
            // ✅ KEY: Display children recursively
            for (FileSystemComponent child : children) {
                child.display(indent + "  ");  // Recursive call with indentation
            }
        }
    }
    
    // ========== CLIENT CODE ==========
    // Treats files and folders uniformly
    
    public static void main(String[] args) {
        System.out.println("=== Composite Pattern: File System ===");
        
        // Create files
        FileSystemComponent file1 = new File("document.txt", 100);
        FileSystemComponent file2 = new File("image.jpg", 500);
        FileSystemComponent file3 = new File("video.mp4", 2000);
        FileSystemComponent file4 = new File("readme.txt", 50);
        
        // Create folders
        Folder documents = new Folder("Documents");
        Folder pictures = new Folder("Pictures");
        Folder root = new Folder("Root");
        
        // ✅ GOOD: Can add files to folders
        documents.add(file1);
        documents.add(file4);
        pictures.add(file2);
        
        // ✅ GOOD: Can add folders to folders (recursive composition)
        root.add(documents);
        root.add(pictures);
        root.add(file3);  // Can also add files directly to root
        
        // ✅ KEY: Client treats files and folders the same way
        System.out.println("\n--- File System Structure ---");
        root.display("");
        
        System.out.println("\n--- Individual Component Sizes ---");
        System.out.println("File 1 size: " + file1.getSize() + " bytes");
        System.out.println("Documents folder size: " + documents.getSize() + " bytes");
        System.out.println("Root folder size: " + root.getSize() + " bytes");
        
        // ✅ Benefits:
        // 1. Uniform interface - same operations on files and folders
        // 2. Recursive composition - folders can contain folders
        // 3. Client simplicity - doesn't need to know if it's file or folder
        // 4. Easy to add new component types
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Uniform Interface: Same operations on individual and composite
 * 2. Recursive Composition: Composite can contain other composites
 * 3. Client Simplicity: Client doesn't need to know if it's leaf or composite
 * 4. Easy Extension: Easy to add new component types
 * 
 * USE WHEN:
 * - Want to represent part-whole hierarchies
 * - Want clients to ignore difference between individual and composite
 * - Have tree structure
 * - Want to apply same operations to individual and groups
 */

