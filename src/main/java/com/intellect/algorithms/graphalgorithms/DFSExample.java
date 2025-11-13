package com.intellect.algorithms.graphalgorithms;

import java.util.*;

/**
 * DFS (Depth-First Search) - Go Deep First
 * 
 * Analogy: Maze exploration - go deep into one path before trying another
 * 
 * Time Complexity: O(V + E)
 * Space Complexity: O(V) for recursion stack
 */
public class DFSExample {
    
    static class Graph {
        private int vertices;
        private List<List<Integer>> adjList;
        
        public Graph(int vertices) {
            this.vertices = vertices;
            this.adjList = new ArrayList<>();
            for (int i = 0; i < vertices; i++) {
                adjList.add(new ArrayList<>());
            }
        }
        
        public void addEdge(int src, int dest) {
            adjList.get(src).add(dest);
            adjList.get(dest).add(src);
        }
        
        // DFS: Recursive - go deep first
        public void dfs(int start) {
            boolean[] visited = new boolean[vertices];
            System.out.println("DFS starting from vertex " + start + ":");
            dfsRecursive(start, visited);
            System.out.println();
        }
        
        private void dfsRecursive(int vertex, boolean[] visited) {
            visited[vertex] = true;
            System.out.print(vertex + " ");
            
            // Go deep into each neighbor
            for (int neighbor : adjList.get(vertex)) {
                if (!visited[neighbor]) {
                    dfsRecursive(neighbor, visited);
                }
            }
        }
        
        // DFS: Iterative using stack
        public void dfsIterative(int start) {
            boolean[] visited = new boolean[vertices];
            Stack<Integer> stack = new Stack<>();
            
            stack.push(start);
            System.out.println("DFS (Iterative) starting from vertex " + start + ":");
            
            while (!stack.isEmpty()) {
                int current = stack.pop();
                
                if (!visited[current]) {
                    visited[current] = true;
                    System.out.print(current + " ");
                    
                    // Push neighbors in reverse order for same result
                    for (int i = adjList.get(current).size() - 1; i >= 0; i--) {
                        int neighbor = adjList.get(current).get(i);
                        if (!visited[neighbor]) {
                            stack.push(neighbor);
                        }
                    }
                }
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);
        
        graph.dfs(0);
        graph.dfsIterative(0);
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Uses stack (LIFO) or recursion - go deep
 * 2. Explores one path completely before backtracking
 * 3. Useful for path finding, cycle detection
 * 4. Time: O(V + E), Space: O(V)
 */

