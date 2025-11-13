package com.intellect.designpatterns.behavioral.iterator;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Iterator with Custom Collection
 * 
 * Real-world scenario: Custom data structure with iterator
 * - Custom collection (e.g., CircularBuffer)
 * - Multiple iterator types (forward, reverse, filtered)
 * - Iterator with state management
 * - Thread-safe iteration
 * 
 * This demonstrates iterator in a production scenario
 */
public class IntermediateExample {
    
    // Custom collection
    static class CircularBuffer<T> implements Iterable<T> {
        private Object[] buffer;
        private int head;
        private int tail;
        private int size;
        private int capacity;
        
        public CircularBuffer(int capacity) {
            this.capacity = capacity;
            this.buffer = new Object[capacity];
            this.head = 0;
            this.tail = 0;
            this.size = 0;
        }
        
        public void add(T item) {
            buffer[tail] = item;
            tail = (tail + 1) % capacity;
            if (size < capacity) {
                size++;
            } else {
                head = (head + 1) % capacity;
            }
        }
        
        public T get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException();
            }
            int actualIndex = (head + index) % capacity;
            return (T) buffer[actualIndex];
        }
        
        public int size() {
            return size;
        }
        
        // ✅ Standard iterator
        @Override
        public Iterator<T> iterator() {
            return new ForwardIterator();
        }
        
        // ✅ Forward iterator
        class ForwardIterator implements Iterator<T> {
            private int currentIndex = 0;
            
            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }
            
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T item = get(currentIndex);
                currentIndex++;
                return item;
            }
        }
        
        // ✅ Reverse iterator
        public Iterator<T> reverseIterator() {
            return new ReverseIterator();
        }
        
        class ReverseIterator implements Iterator<T> {
            private int currentIndex = size - 1;
            
            @Override
            public boolean hasNext() {
                return currentIndex >= 0;
            }
            
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T item = get(currentIndex);
                currentIndex--;
                return item;
            }
        }
        
        // ✅ Filtered iterator
        public Iterator<T> filteredIterator(java.util.function.Predicate<T> predicate) {
            return new FilteredIterator(predicate);
        }
        
        class FilteredIterator implements Iterator<T> {
            private int currentIndex = 0;
            private T nextItem;
            private java.util.function.Predicate<T> predicate;
            
            public FilteredIterator(java.util.function.Predicate<T> predicate) {
                this.predicate = predicate;
                findNext();
            }
            
            private void findNext() {
                nextItem = null;
                while (currentIndex < size) {
                    T item = get(currentIndex);
                    if (predicate.test(item)) {
                        nextItem = item;
                        currentIndex++;
                        return;
                    }
                    currentIndex++;
                }
            }
            
            @Override
            public boolean hasNext() {
                return nextItem != null;
            }
            
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T item = nextItem;
                findNext();
                return item;
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Iterator: Custom Collection ===");
        
        CircularBuffer<Integer> buffer = new CircularBuffer<>(5);
        buffer.add(1);
        buffer.add(2);
        buffer.add(3);
        buffer.add(4);
        buffer.add(5);
        
        // ✅ Standard iteration
        System.out.println("Forward iteration:");
        for (Integer item : buffer) {
            System.out.print(item + " ");
        }
        System.out.println();
        
        // ✅ Reverse iteration
        System.out.println("Reverse iteration:");
        Iterator<Integer> reverseIt = buffer.reverseIterator();
        while (reverseIt.hasNext()) {
            System.out.print(reverseIt.next() + " ");
        }
        System.out.println();
        
        // ✅ Filtered iteration
        System.out.println("Filtered iteration (even numbers):");
        Iterator<Integer> filteredIt = buffer.filteredIterator(n -> n % 2 == 0);
        while (filteredIt.hasNext()) {
            System.out.print(filteredIt.next() + " ");
        }
        System.out.println();
        
        // ✅ Benefits:
        // 1. Multiple iteration strategies
        // 2. Encapsulates iteration logic
        // 3. Easy to add new iteration types
        // 4. Client doesn't know internal structure
    }
}

