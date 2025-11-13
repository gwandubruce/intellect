package com.intellect.algorithms.dynamicprogramming;

/**
 * DYNAMIC PROGRAMMING - Fibonacci with Memoization
 * 
 * Analogy: Writing down answers to avoid recalculating
 * - Without DP: Calculate F(5) needs F(4) and F(3)
 *   F(4) needs F(3) and F(2), F(3) needs F(2) and F(1)
 *   Lots of repeated calculations!
 * - With DP: Calculate once, store result, reuse it
 * 
 * Problem: Calculate Fibonacci number
 * F(0) = 0, F(1) = 1, F(n) = F(n-1) + F(n-2)
 * 
 * Time Complexity:
 * - Without DP: O(2^n) - exponential!
 * - With DP: O(n) - linear!
 * 
 * Space Complexity: O(n) - memoization array
 */
public class FibonacciDP {
    
    // MEMOIZATION (Top-Down): Store results as we calculate
    public static long fibonacciMemo(int n, long[] memo) {
        // Base cases
        if (n == 0) return 0;
        if (n == 1) return 1;
        
        // If already calculated, return stored result
        if (memo[n] != 0) {
            return memo[n];
        }
        
        // Calculate and store result
        memo[n] = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        return memo[n];
    }
    
    // TABULATION (Bottom-Up): Build table from bottom
    public static long fibonacciTab(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        
        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        
        // Build from bottom up
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        
        return dp[n];
    }
    
    // Space-optimized version: O(1) space
    public static long fibonacciOptimized(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        
        long prev2 = 0;  // F(0)
        long prev1 = 1;  // F(1)
        
        for (int i = 2; i <= n; i++) {
            long current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
    
    // Naive recursive (for comparison - SLOW!)
    public static long fibonacciNaive(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacciNaive(n - 1) + fibonacciNaive(n - 2);
    }
    
    public static void main(String[] args) {
        int n = 40;
        
        System.out.println("=== Naive Recursive (SLOW!) ===");
        long start = System.currentTimeMillis();
        long result1 = fibonacciNaive(n);
        long time1 = System.currentTimeMillis() - start;
        System.out.println("F(" + n + ") = " + result1);
        System.out.println("Time: " + time1 + " ms");
        
        System.out.println("\n=== Memoization (Top-Down) ===");
        start = System.currentTimeMillis();
        long[] memo = new long[n + 1];
        long result2 = fibonacciMemo(n, memo);
        long time2 = System.currentTimeMillis() - start;
        System.out.println("F(" + n + ") = " + result2);
        System.out.println("Time: " + time2 + " ms");
        
        System.out.println("\n=== Tabulation (Bottom-Up) ===");
        start = System.currentTimeMillis();
        long result3 = fibonacciTab(n);
        long time3 = System.currentTimeMillis() - start;
        System.out.println("F(" + n + ") = " + result3);
        System.out.println("Time: " + time3 + " ms");
        
        System.out.println("\n=== Space-Optimized ===");
        start = System.currentTimeMillis();
        long result4 = fibonacciOptimized(n);
        long time4 = System.currentTimeMillis() - start;
        System.out.println("F(" + n + ") = " + result4);
        System.out.println("Time: " + time4 + " ms");
        
        System.out.println("\nSpeedup: " + (time1 / (double) time2) + "x faster with DP!");
    }
}

/**
 * KEY DP CONCEPTS:
 * 
 * 1. Overlapping Subproblems: Same subproblems calculated multiple times
 * 2. Optimal Substructure: Optimal solution contains optimal solutions to subproblems
 * 3. Memoization: Store results to avoid recalculation (top-down)
 * 4. Tabulation: Build table from bottom up (bottom-up)
 * 
 * WHEN TO USE DP:
 * - Optimization problems
 * - Overlapping subproblems
 * - Optimal substructure
 * - Examples: Fibonacci, Longest Common Subsequence, Knapsack
 */

