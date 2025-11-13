package com.intellect.algorithms.sorting;

/**
 * BUBBLE SORT - Simple but Slow
 * 
 * Analogy: Bubbles rising to surface - largest elements "bubble up"
 * 
 * Time Complexity: O(n²)
 * Space Complexity: O(1)
 * 
 * Stable: Yes
 */
public class BubbleSortExample {
    
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        
        // Outer loop: number of passes
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            
            // Inner loop: compare adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                // If current > next, swap (bubble up larger element)
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            
            // Optimization: If no swaps, array is sorted
            if (!swapped) {
                break;
            }
        }
    }
    
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Original array:");
        printArray(arr);
        
        bubbleSort(arr);
        
        System.out.println("\nSorted array:");
        printArray(arr);
        
        System.out.println("\nTime Complexity: O(n²)");
        System.out.println("Space Complexity: O(1)");
        System.out.println("Simple but slow - not used in practice");
    }
    
    private static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Compare adjacent elements
 * 2. Swap if out of order
 * 3. Largest elements "bubble up" to end
 * 4. O(n²) time - slow but simple
 * 5. O(1) space - in-place sorting
 */

