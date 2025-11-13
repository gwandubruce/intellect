package com.intellect.designpatterns.behavioral.iterator;

import java.util.*;
import java.util.concurrent.*;

/**
 * ADVANCED EXAMPLE: Iterator with Thread Safety and Lazy Evaluation
 * 
 * Advanced scenario: Large dataset iterator
 * - Lazy evaluation for large datasets
 * - Thread-safe iteration
 * - Pagination support
 * - Iterator with resource management
 * 
 * This demonstrates advanced iterator patterns
 */
public class AdvancedExample {
    
    // Large dataset with lazy loading
    static class LargeDataset<T> implements Iterable<T> {
        private final DataProvider<T> provider;
        private final int pageSize;
        
        public LargeDataset(DataProvider<T> provider, int pageSize) {
            this.provider = provider;
            this.pageSize = pageSize;
        }
        
        @Override
        public Iterator<T> iterator() {
            return new LazyIterator();
        }
        
        // ✅ Lazy iterator with pagination
        class LazyIterator implements Iterator<T> {
            private List<T> currentPage = new ArrayList<>();
            private int currentIndex = 0;
            private int currentPageNumber = 0;
            private boolean hasMore = true;
            
            @Override
            public boolean hasNext() {
                if (currentIndex < currentPage.size()) {
                    return true;
                }
                
                if (!hasMore) {
                    return false;
                }
                
                // Load next page
                loadNextPage();
                return currentIndex < currentPage.size();
            }
            
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T item = currentPage.get(currentIndex);
                currentIndex++;
                return item;
            }
            
            private void loadNextPage() {
                currentPage = provider.fetchPage(currentPageNumber, pageSize);
                currentPageNumber++;
                currentIndex = 0;
                
                if (currentPage.size() < pageSize) {
                    hasMore = false;
                }
            }
        }
        
        // Thread-safe iterator
        public Iterator<T> threadSafeIterator() {
            return new ThreadSafeIterator();
        }
        
        class ThreadSafeIterator implements Iterator<T> {
            private final Iterator<T> delegate;
            private final Object lock = new Object();
            
            public ThreadSafeIterator() {
                this.delegate = iterator();
            }
            
            @Override
            public boolean hasNext() {
                synchronized (lock) {
                    return delegate.hasNext();
                }
            }
            
            @Override
            public T next() {
                synchronized (lock) {
                    return delegate.next();
                }
            }
        }
    }
    
    // Data provider interface
    interface DataProvider<T> {
        List<T> fetchPage(int pageNumber, int pageSize);
    }
    
    // Example implementation
    static class DatabaseDataProvider implements DataProvider<Integer> {
        @Override
        public List<Integer> fetchPage(int pageNumber, int pageSize) {
            System.out.println("Fetching page " + pageNumber + " with size " + pageSize);
            List<Integer> page = new ArrayList<>();
            int start = pageNumber * pageSize;
            int end = start + pageSize;
            for (int i = start; i < end && i < 100; i++) {  // Simulate 100 items
                page.add(i);
            }
            return page;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Iterator: Lazy Loading ===");
        
        LargeDataset<Integer> dataset = new LargeDataset<>(
            new DatabaseDataProvider(),
            10  // Page size
        );
        
        // ✅ Lazy iteration - loads pages on demand
        Iterator<Integer> it = dataset.iterator();
        int count = 0;
        while (it.hasNext() && count < 25) {  // Only iterate first 25 items
            System.out.print(it.next() + " ");
            count++;
        }
        System.out.println();
        
        // ✅ Benefits:
        // 1. Lazy loading - loads data on demand
        // 2. Memory efficient - only loads current page
        // 3. Thread-safe option available
        // 4. Pagination support
    }
}

