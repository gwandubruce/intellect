package com.intellect.datastructures.arrays;

/**
 * SIMPLE EXAMPLE: Arrays Basics
 * 
 * Analogy: Bookshelf with numbered slots - direct access by index
 * 
 * Demonstrates:
 * - Array creation and initialization
 * - Direct access (O(1))
 * - Iteration
 * - Common operations
 */
public class SimpleExample {
    
    public static void main(String[] args) {
        // Array creation
        int[] numbers = new int[5];  // Array of 5 integers
        // Initially all zeros: [0, 0, 0, 0, 0]
        
        // Initialize with values
        int[] scores = {85, 92, 78, 96, 88};
        // Array: [85, 92, 78, 96, 88]
        // Index:  0   1   2   3   4
        
        // DIRECT ACCESS: O(1) - Like opening a specific book slot
        System.out.println("First score: " + scores[0]);  // 85
        System.out.println("Third score: " + scores[2]);  // 78
        
        // Modify element: O(1)
        scores[1] = 95;
        System.out.println("Updated second score: " + scores[1]);
        
        // Array length
        System.out.println("Array size: " + scores.length);
        
        // Iteration
        System.out.println("\nAll scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Index " + i + ": " + scores[i]);
        }
        
        // Enhanced for loop
        System.out.println("\nUsing enhanced for:");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();
        
        // Search: O(n) - Must check each element
        int target = 96;
        int index = linearSearch(scores, target);
        if (index != -1) {
            System.out.println("Found " + target + " at index " + index);
        } else {
            System.out.println(target + " not found");
        }
        
        // Find max: O(n)
        int max = findMax(scores);
        System.out.println("Maximum score: " + max);
    }
    
    // Linear Search: O(n) - Check each element
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;  // Found at index i
            }
        }
        return -1;  // Not found
    }
    
    // Find Maximum: O(n)
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Direct Access: arr[index] is O(1) - instant access
 * 2. Fixed Size: Size determined at creation
 * 3. Contiguous: Elements stored next to each other in memory
 * 4. Search: O(n) - must check each element
 * 5. Memory: Efficient - no overhead for pointers
 */

