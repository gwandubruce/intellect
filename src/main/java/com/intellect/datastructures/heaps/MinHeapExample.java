package com.intellect.datastructures.heaps;

import java.util.ArrayList;
import java.util.List;

/**
 * MIN HEAP EXAMPLE
 * 
 * Analogy: Priority queue - smallest element at top
 */
public class MinHeapExample {
    
    static class MinHeap {
        private List<Integer> heap;
        
        public MinHeap() {
            this.heap = new ArrayList<>();
        }
        
        public void insert(int value) {
            heap.add(value);
            bubbleUp(heap.size() - 1);
        }
        
        public int extractMin() {
            if (heap.isEmpty()) {
                throw new RuntimeException("Heap is empty");
            }
            int min = heap.get(0);
            heap.set(0, heap.get(heap.size() - 1));
            heap.remove(heap.size() - 1);
            if (!heap.isEmpty()) {
                bubbleDown(0);
            }
            return min;
        }
        
        private void bubbleUp(int index) {
            int parent = (index - 1) / 2;
            if (index > 0 && heap.get(index) < heap.get(parent)) {
                swap(index, parent);
                bubbleUp(parent);
            }
        }
        
        private void bubbleDown(int index) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;
            
            if (left < heap.size() && heap.get(left) < heap.get(smallest)) {
                smallest = left;
            }
            if (right < heap.size() && heap.get(right) < heap.get(smallest)) {
                smallest = right;
            }
            
            if (smallest != index) {
                swap(index, smallest);
                bubbleDown(smallest);
            }
        }
        
        private void swap(int i, int j) {
            int temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
        
        public int peek() {
            return heap.get(0);
        }
    }
    
    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        heap.insert(5);
        heap.insert(3);
        heap.insert(8);
        heap.insert(1);
        heap.insert(9);
        
        System.out.println("Min: " + heap.peek());
        System.out.println("Extract min: " + heap.extractMin());
        System.out.println("New min: " + heap.peek());
    }
}

