package com.intellect.datastructures.trees;

/**
 * BINARY TREE EXAMPLE
 * 
 * Analogy: Family tree - hierarchical structure
 */
public class BinaryTreeExample {
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
    }
    
    // In-order traversal: Left → Root → Right
    public static void inOrder(TreeNode root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.val + " ");
            inOrder(root.right);
        }
    }
    
    // Pre-order traversal: Root → Left → Right
    public static void preOrder(TreeNode root) {
        if (root != null) {
            System.out.print(root.val + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }
    
    // Post-order traversal: Left → Right → Root
    public static void postOrder(TreeNode root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.val + " ");
        }
    }
    
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        
        System.out.print("In-order: ");
        inOrder(root);
        System.out.println();
        
        System.out.print("Pre-order: ");
        preOrder(root);
        System.out.println();
        
        System.out.print("Post-order: ");
        postOrder(root);
        System.out.println();
    }
}

