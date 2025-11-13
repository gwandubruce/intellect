package com.intellect.datastructures.queues;

import java.util.PriorityQueue;

/**
 * PRIORITY QUEUE EXAMPLE
 * 
 * Analogy: Emergency room - most urgent patient seen first
 * 
 * Elements are ordered by priority, not insertion order
 */
public class PriorityQueueExample {
    
    public static void main(String[] args) {
        // Min priority queue (smallest element has highest priority)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5);
        minHeap.offer(2);
        minHeap.offer(8);
        minHeap.offer(1);
        minHeap.offer(9);
        
        System.out.println("Min Priority Queue:");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " ");  // Removes smallest first
        }
        System.out.println();
        
        // Max priority queue (largest element has highest priority)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        maxHeap.offer(5);
        maxHeap.offer(2);
        maxHeap.offer(8);
        maxHeap.offer(1);
        maxHeap.offer(9);
        
        System.out.println("\nMax Priority Queue:");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " ");  // Removes largest first
        }
        System.out.println();
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Elements ordered by priority
 * 2. Implemented using heap
 * 3. O(log n) insert, O(log n) remove
 * 4. O(1) peek at highest priority element
 */

