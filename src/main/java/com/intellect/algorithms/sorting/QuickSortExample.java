package com.intellect.algorithms.sorting;

/**
 * QUICK SORT - The Divide and Conquer Organizer
 * 
 * Analogy: Organizing books - pick a middle book (pivot), 
 * put smaller books left, larger books right, repeat for each side
 * 
 * Time Complexity:
 * - Average: O(n log n)
 * - Worst: O(n²) - when pivot is always smallest/largest
 * - Best: O(n log n)
 * 
 * Space Complexity: O(log n) - recursion stack
 */
public class QuickSortExample {
    
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition: Put pivot in correct position
            // Returns index of pivot
            int pivotIndex = partition(arr, low, high);
            
            // Recursively sort left and right subarrays
            quickSort(arr, low, pivotIndex - 1);   // Sort left side
            quickSort(arr, pivotIndex + 1, high);  // Sort right side
        }
    }
    
    /**
     * Partition: Rearrange array so that:
     * - Elements < pivot are on left
     * - Elements > pivot are on right
     * - Pivot is in correct position
     */
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];  // Choose last element as pivot
        int i = low - 1;  // Index of smaller element
        
        for (int j = low; j < high; j++) {
            // If current element is smaller than pivot
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        
        // Place pivot in correct position
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Original array:");
        printArray(arr);
        
        quickSort(arr, 0, arr.length - 1);
        
        System.out.println("\nSorted array:");
        printArray(arr);
    }
    
    private static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

/**
 * HOW IT WORKS:
 * 
 * 1. Pick pivot (usually last element)
 * 2. Partition: Rearrange so elements < pivot are left, > pivot are right
 * 3. Recursively sort left and right subarrays
 * 
 * EXAMPLE:
 * [64, 34, 25, 12, 22, 11, 90]
 * Pivot: 90
 * Partition: [64, 34, 25, 12, 22, 11] | [90]
 * 
 * Recursively sort [64, 34, 25, 12, 22, 11]
 * Pivot: 11
 * Partition: [] | [11] | [64, 34, 25, 12, 22]
 * 
 * Continue until sorted...
 */

