package com.intellect.datastructures.queues;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Queue Implementation
 * 
 * Analogy: Line at bank - FIFO (First In, First Out)
 */
public class SimpleExample {
    
    static class Queue {
        private List<Integer> items;
        
        public Queue() {
            this.items = new ArrayList<>();
        }
        
        // Enqueue: O(1) - Add to back
        public void enqueue(int item) {
            items.add(item);
        }
        
        // Dequeue: O(1) - Remove from front
        public int dequeue() {
            if (isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return items.remove(0);
        }
        
        // Peek: O(1) - View front without removing
        public int peek() {
            if (isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return items.get(0);
        }
        
        public boolean isEmpty() {
            return items.isEmpty();
        }
        
        public int size() {
            return items.size();
        }
    }
    
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        System.out.println("Front: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Front: " + queue.peek());
    }
}

