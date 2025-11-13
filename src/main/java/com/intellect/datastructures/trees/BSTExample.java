package com.intellect.datastructures.trees;

/**
 * BINARY SEARCH TREE (BST) EXAMPLE
 * 
 * Analogy: Dictionary - left < root < right
 * 
 * Time Complexity:
 * - Search: O(log n) average, O(n) worst (unbalanced)
 * - Insert: O(log n) average, O(n) worst
 * - Delete: O(log n) average, O(n) worst
 */
public class BSTExample {
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
    }
    
    static class BST {
        private TreeNode root;
        
        // Insert: O(log n) average
        public void insert(int val) {
            root = insertRecursive(root, val);
        }
        
        private TreeNode insertRecursive(TreeNode node, int val) {
            if (node == null) {
                return new TreeNode(val);
            }
            
            if (val < node.val) {
                node.left = insertRecursive(node.left, val);
            } else if (val > node.val) {
                node.right = insertRecursive(node.right, val);
            }
            
            return node;
        }
        
        // Search: O(log n) average
        public boolean search(int val) {
            return searchRecursive(root, val);
        }
        
        private boolean searchRecursive(TreeNode node, int val) {
            if (node == null) {
                return false;
            }
            
            if (val == node.val) {
                return true;
            } else if (val < node.val) {
                return searchRecursive(node.left, val);
            } else {
                return searchRecursive(node.right, val);
            }
        }
        
        // In-order traversal: Left → Root → Right (sorted order)
        public void inOrder() {
            inOrderRecursive(root);
            System.out.println();
        }
        
        private void inOrderRecursive(TreeNode node) {
            if (node != null) {
                inOrderRecursive(node.left);
                System.out.print(node.val + " ");
                inOrderRecursive(node.right);
            }
        }
    }
    
    public static void main(String[] args) {
        BST bst = new BST();
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);
        
        System.out.print("In-order traversal (sorted): ");
        bst.inOrder();
        
        System.out.println("Search 40: " + bst.search(40));
        System.out.println("Search 100: " + bst.search(100));
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Left < Root < Right property
 * 2. O(log n) average for balanced tree
 * 3. O(n) worst case if unbalanced
 * 4. In-order traversal gives sorted order
 */

