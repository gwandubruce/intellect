package com.intellect.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * BAD EXAMPLE: Treating Leaf and Composite Differently
 * 
 * Problem: Client must know if it's a file or folder, different handling
 * 
 * Anti-patterns demonstrated:
 * - Different interfaces for files and folders
 * - Client must check type before operations
 * - Code duplication
 * - Can't treat uniformly
 */
public class BadExample {
    
    // ❌ BAD: Separate classes without common interface
    
    static class File {
        private String name;
        private int size;
        
        public File(String name, int size) {
            this.name = name;
            this.size = size;
        }
        
        public String getName() {
            return name;
        }
        
        public int getSize() {
            return size;
        }
        
        public void display(String indent) {
            System.out.println(indent + "📄 " + name + " (" + size + " bytes)");
        }
    }
    
    static class Folder {
        private String name;
        private List<File> files;  // ❌ PROBLEM: Can only contain files, not folders!
        private List<Folder> folders;  // ❌ PROBLEM: Separate list for folders
        
        public Folder(String name) {
            this.name = name;
            this.files = new ArrayList<>();
            this.folders = new ArrayList<>();
        }
        
        public void addFile(File file) {
            files.add(file);
        }
        
        public void addFolder(Folder folder) {
            folders.add(folder);
        }
        
        public int getSize() {
            int totalSize = 0;
            // ❌ PROBLEM: Must handle files and folders separately
            for (File file : files) {
                totalSize += file.getSize();
            }
            for (Folder folder : folders) {
                totalSize += folder.getSize();  // Recursive, but awkward
            }
            return totalSize;
        }
        
        public void display(String indent) {
            System.out.println(indent + "📁 " + name + " (" + getSize() + " bytes)");
            // ❌ PROBLEM: Must display files and folders separately
            for (File file : files) {
                file.display(indent + "  ");
            }
            for (Folder folder : folders) {
                folder.display(indent + "  ");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Different Handling ===");
        
        // ❌ PROBLEM: Must create files and folders separately
        File file1 = new File("document.txt", 100);
        File file2 = new File("image.jpg", 500);
        Folder folder1 = new Folder("Documents");
        Folder folder2 = new Folder("Pictures");
        Folder root = new Folder("Root");
        
        // ❌ PROBLEM: Must use different methods for files and folders
        folder1.addFile(file1);
        folder2.addFile(file2);
        root.addFolder(folder1);
        root.addFolder(folder2);
        
        // ❌ PROBLEM: Client must know if it's file or folder
        // Can't treat uniformly
        System.out.println("\n--- File System Structure ---");
        root.display("");
        
        // ❌ PROBLEM: Can't have a method that works on both
        // Must check type:
        Object component = file1;  // Could be file or folder
        if (component instanceof File) {
            File f = (File) component;
            System.out.println("File size: " + f.getSize());
        } else if (component instanceof Folder) {
            Folder f = (Folder) component;
            System.out.println("Folder size: " + f.getSize());
        }
        
        // ❌ PROBLEMS:
        // 1. Different interfaces - can't treat uniformly
        // 2. Type checking required - client must know type
        // 3. Code duplication - similar logic in multiple places
        // 4. Hard to extend - adding new component type requires changes everywhere
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Different Interfaces: Files and folders have different methods
 * 2. Type Checking: Client must check type before operations
 * 3. Code Duplication: Similar logic repeated for files and folders
 * 4. Can't Treat Uniformly: Can't have single method that works on both
 * 5. Hard to Extend: Adding new component type requires changes everywhere
 * 
 * SOLUTION: Use Composite Pattern with common interface!
 */

