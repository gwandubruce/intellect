package com.intellect.designpatterns.behavioral.strategy;

import java.util.*;
import java.util.function.Function;

/**
 * ADVANCED EXAMPLE: Strategy with Lambda and Functional Approach
 * 
 * Advanced scenario: Sorting strategies with functional programming
 * - Multiple sorting strategies
 * - Lambda-based strategies
 * - Strategy registry
 * - Composite strategies
 * 
 * This demonstrates advanced strategy patterns
 */
public class AdvancedExample {
    
    // Strategy interface using functional approach
    @FunctionalInterface
    interface SortStrategy<T> {
        void sort(List<T> list);
    }
    
    // Context with generic type
    static class Sorter<T> {
        private SortStrategy<T> strategy;
        
        public Sorter(SortStrategy<T> strategy) {
            this.strategy = strategy;
        }
        
        public void setStrategy(SortStrategy<T> strategy) {
            this.strategy = strategy;
        }
        
        public void sort(List<T> list) {
            strategy.sort(list);
        }
    }
    
    // Strategy registry
    static class SortStrategyRegistry {
        private static final Map<String, SortStrategy<Integer>> integerStrategies = new HashMap<>();
        
        static {
            // ✅ Lambda-based strategies
            register("bubble", list -> {
                for (int i = 0; i < list.size(); i++) {
                    for (int j = 0; j < list.size() - i - 1; j++) {
                        if (list.get(j) > list.get(j + 1)) {
                            Collections.swap(list, j, j + 1);
                        }
                    }
                }
            });
            
            register("quick", list -> Collections.sort(list));
            
            register("reverse", list -> Collections.sort(list, Collections.reverseOrder()));
        }
        
        public static void register(String name, SortStrategy<Integer> strategy) {
            integerStrategies.put(name, strategy);
        }
        
        public static SortStrategy<Integer> getStrategy(String name) {
            return integerStrategies.get(name);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Strategy: Functional Approach ===");
        
        List<Integer> numbers = new ArrayList<>(Arrays.asList(64, 34, 25, 12, 22, 11, 90));
        
        // ✅ Use lambda strategy
        Sorter<Integer> sorter = new Sorter<>(SortStrategyRegistry.getStrategy("bubble"));
        System.out.println("Original: " + numbers);
        sorter.sort(numbers);
        System.out.println("Sorted (bubble): " + numbers);
        
        // ✅ Switch strategy
        numbers = new ArrayList<>(Arrays.asList(64, 34, 25, 12, 22, 11, 90));
        sorter.setStrategy(SortStrategyRegistry.getStrategy("reverse"));
        sorter.sort(numbers);
        System.out.println("Sorted (reverse): " + numbers);
        
        // ✅ Custom lambda strategy
        numbers = new ArrayList<>(Arrays.asList(64, 34, 25, 12, 22, 11, 90));
        sorter.setStrategy(list -> {
            // Custom sorting logic
            list.sort((a, b) -> Integer.compare(a % 10, b % 10));  // Sort by last digit
        });
        sorter.sort(numbers);
        System.out.println("Sorted (by last digit): " + numbers);
        
        // ✅ Benefits:
        // 1. Functional approach - lambda strategies
        // 2. Strategy registry - centralized strategies
        // 3. Generic context - works with any type
        // 4. Easy to add new strategies
    }
}

