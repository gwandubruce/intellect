package com.intellect.datastructures.graphs;

import java.util.*;

/**
 * DIJKSTRA'S ALGORITHM - Shortest Path in Weighted Graph
 * 
 * Analogy: GPS navigation - always take shortest known path first
 * 
 * Time Complexity: O((V + E) log V) with priority queue
 * Space Complexity: O(V)
 */
public class DijkstraExample {
    
    static class Edge {
        int dest;
        int weight;
        
        Edge(int dest, int weight) {
            this.dest = dest;
            this.weight = weight;
        }
    }
    
    static class Graph {
        private int vertices;
        private List<List<Edge>> adjList;
        
        public Graph(int vertices) {
            this.vertices = vertices;
            this.adjList = new ArrayList<>();
            for (int i = 0; i < vertices; i++) {
                adjList.add(new ArrayList<>());
            }
        }
        
        public void addEdge(int src, int dest, int weight) {
            adjList.get(src).add(new Edge(dest, weight));
            adjList.get(dest).add(new Edge(src, weight));  // Undirected
        }
        
        // Dijkstra's algorithm: Find shortest path from source to all vertices
        public int[] dijkstra(int source) {
            int[] distance = new int[vertices];
            boolean[] visited = new boolean[vertices];
            Arrays.fill(distance, Integer.MAX_VALUE);
            distance[source] = 0;
            
            // Priority queue: (distance, vertex)
            PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
            pq.offer(new int[]{0, source});
            
            while (!pq.isEmpty()) {
                int[] current = pq.poll();
                int u = current[1];
                
                if (visited[u]) continue;
                visited[u] = true;
                
                // Relax edges
                for (Edge edge : adjList.get(u)) {
                    int v = edge.dest;
                    int weight = edge.weight;
                    
                    if (!visited[v] && distance[u] + weight < distance[v]) {
                        distance[v] = distance[u] + weight;
                        pq.offer(new int[]{distance[v], v});
                    }
                }
            }
            
            return distance;
        }
    }
    
    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 8);
        graph.addEdge(2, 4, 10);
        graph.addEdge(3, 4, 2);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 3);
        
        int[] distances = graph.dijkstra(0);
        
        System.out.println("Shortest distances from vertex 0:");
        for (int i = 0; i < distances.length; i++) {
            System.out.println("To vertex " + i + ": " + distances[i]);
        }
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Greedy algorithm - always picks shortest known path
 * 2. Works with non-negative weights
 * 3. Uses priority queue for efficiency
 * 4. Finds shortest path from source to all vertices
 */

