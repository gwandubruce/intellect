package com.intellect.algorithms.graphalgorithms;

import java.util.*;

/**
 * BFS (Breadth-First Search) - Level by Level
 * 
 * Analogy: Ripples in water - explore level by level
 * 
 * Time Complexity: O(V + E) where V = vertices, E = edges
 * Space Complexity: O(V) for queue
 */
public class BFSExample {
    
    // Graph representation using adjacency list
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
            adjList.get(dest).add(src);  // Undirected graph
        }
        
        // BFS: Explore level by level
        public void bfs(int start) {
            boolean[] visited = new boolean[vertices];
            Queue<Integer> queue = new LinkedList<>();
            
            visited[start] = true;
            queue.offer(start);
            
            System.out.println("BFS starting from vertex " + start + ":");
            
            while (!queue.isEmpty()) {
                int current = queue.poll();
                System.out.print(current + " ");
                
                // Visit all neighbors
                for (int neighbor : adjList.get(current)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
            System.out.println();
        }
        
        // BFS to find shortest path (unweighted graph)
        public int shortestPath(int start, int end) {
            boolean[] visited = new boolean[vertices];
            int[] distance = new int[vertices];
            Queue<Integer> queue = new LinkedList<>();
            
            visited[start] = true;
            queue.offer(start);
            distance[start] = 0;
            
            while (!queue.isEmpty()) {
                int current = queue.poll();
                
                if (current == end) {
                    return distance[current];
                }
                
                for (int neighbor : adjList.get(current)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        distance[neighbor] = distance[current] + 1;
                        queue.offer(neighbor);
                    }
                }
            }
            
            return -1;  // No path found
        }
    }
    
    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);
        
        graph.bfs(0);
        
        int shortest = graph.shortestPath(0, 5);
        System.out.println("Shortest path from 0 to 5: " + shortest + " edges");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Uses queue (FIFO) - level by level
 * 2. Explores all neighbors before going deeper
 * 3. Finds shortest path in unweighted graph
 * 4. Time: O(V + E), Space: O(V)
 */

