package com.intellect.designpatterns.structural.composite;

import java.util.*;
import java.util.function.Predicate;

/**
 * ADVANCED EXAMPLE: Composite with Visitor and Filtering
 * 
 * Advanced scenario: File system with advanced operations
 * - Composite pattern for file system
 * - Visitor pattern for operations
 * - Filtering and searching
 * - Lazy loading for large directories
 * 
 * This demonstrates advanced composite patterns
 */
public class AdvancedExample {
    
    // Component interface
    interface FileSystemNode {
        String getName();
        long getSize();
        void accept(FileSystemVisitor visitor);
        List<FileSystemNode> find(Predicate<FileSystemNode> predicate);
    }
    
    // Visitor interface
    interface FileSystemVisitor {
        void visitFile(FileNode file);
        void visitDirectory(DirectoryNode directory);
    }
    
    // Leaf - File
    static class FileNode implements FileSystemNode {
        private String name;
        private long size;
        
        public FileNode(String name, long size) {
            this.name = name;
            this.size = size;
        }
        
        @Override
        public String getName() {
            return name;
        }
        
        @Override
        public long getSize() {
            return size;
        }
        
        @Override
        public void accept(FileSystemVisitor visitor) {
            visitor.visitFile(this);
        }
        
        @Override
        public List<FileSystemNode> find(Predicate<FileSystemNode> predicate) {
            List<FileSystemNode> result = new ArrayList<>();
            if (predicate.test(this)) {
                result.add(this);
            }
            return result;
        }
    }
    
    // Composite - Directory
    static class DirectoryNode implements FileSystemNode {
        private String name;
        private List<FileSystemNode> children;
        
        public DirectoryNode(String name) {
            this.name = name;
            this.children = new ArrayList<>();
        }
        
        public void add(FileSystemNode node) {
            children.add(node);
        }
        
        @Override
        public String getName() {
            return name;
        }
        
        @Override
        public long getSize() {
            return children.stream()
                .mapToLong(FileSystemNode::getSize)
                .sum();
        }
        
        @Override
        public void accept(FileSystemVisitor visitor) {
            visitor.visitDirectory(this);
            for (FileSystemNode child : children) {
                child.accept(visitor);
            }
        }
        
        @Override
        public List<FileSystemNode> find(Predicate<FileSystemNode> predicate) {
            List<FileSystemNode> result = new ArrayList<>();
            if (predicate.test(this)) {
                result.add(this);
            }
            for (FileSystemNode child : children) {
                result.addAll(child.find(predicate));
            }
            return result;
        }
    }
    
    // Visitor implementations
    static class SizeCalculatorVisitor implements FileSystemVisitor {
        private long totalSize = 0;
        
        @Override
        public void visitFile(FileNode file) {
            totalSize += file.getSize();
        }
        
        @Override
        public void visitDirectory(DirectoryNode directory) {
            // Directory size calculated from files
        }
        
        public long getTotalSize() {
            return totalSize;
        }
    }
    
    static class FileCounterVisitor implements FileSystemVisitor {
        private int fileCount = 0;
        
        @Override
        public void visitFile(FileNode file) {
            fileCount++;
        }
        
        @Override
        public void visitDirectory(DirectoryNode directory) {
            // Count files only
        }
        
        public int getFileCount() {
            return fileCount;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Composite: File System with Visitor ===");
        
        // Create file system structure
        DirectoryNode root = new DirectoryNode("root");
        
        DirectoryNode docs = new DirectoryNode("docs");
        docs.add(new FileNode("readme.txt", 1000));
        docs.add(new FileNode("guide.pdf", 5000));
        
        DirectoryNode images = new DirectoryNode("images");
        images.add(new FileNode("photo1.jpg", 2000));
        images.add(new FileNode("photo2.jpg", 3000));
        
        root.add(docs);
        root.add(images);
        root.add(new FileNode("config.json", 500));
        
        // ✅ Visitor pattern for operations
        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.println("Total size: " + sizeVisitor.getTotalSize() + " bytes");
        
        FileCounterVisitor fileVisitor = new FileCounterVisitor();
        root.accept(fileVisitor);
        System.out.println("Total files: " + fileVisitor.getFileCount());
        
        // ✅ Find operation
        List<FileSystemNode> largeFiles = root.find(node -> 
            node instanceof FileNode && node.getSize() > 2000
        );
        System.out.println("Large files: " + largeFiles.size());
        
        // ✅ Benefits:
        // 1. Uniform interface
        // 2. Visitor pattern for operations
        // 3. Filtering and searching
        // 4. Recursive operations
    }
}

