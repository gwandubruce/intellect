package com.intellect.datastructures.graphs;

import java.util.*;

/**
 * GRAPH REPRESENTATION EXAMPLES
 * 
 * Demonstrates different ways to represent graphs
 * 
 * Analogy: Network of connections - cities connected by roads
 */
public class GraphRepresentation {
    
    // Representation 1: Adjacency List (Most common)
    static class GraphAdjacencyList {
        private int vertices;
        private List<List<Integer>> adjList;
        
        public GraphAdjacencyList(int vertices) {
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
        
        public void printGraph() {
            for (int i = 0; i < vertices; i++) {
                System.out.print("Vertex " + i + ": ");
                for (Integer neighbor : adjList.get(i)) {
                    System.out.print(neighbor + " ");
                }
                System.out.println();
            }
        }
    }
    
    // Representation 2: Adjacency Matrix
    static class GraphAdjacencyMatrix {
        private int vertices;
        private int[][] adjMatrix;
        
        public GraphAdjacencyMatrix(int vertices) {
            this.vertices = vertices;
            this.adjMatrix = new int[vertices][vertices];
        }
        
        public void addEdge(int src, int dest) {
            adjMatrix[src][dest] = 1;
            adjMatrix[dest][src] = 1;  // Undirected graph
        }
        
        public void printGraph() {
            System.out.print("   ");
            for (int i = 0; i < vertices; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
            
            for (int i = 0; i < vertices; i++) {
                System.out.print(i + ": ");
                for (int j = 0; j < vertices; j++) {
                    System.out.print(adjMatrix[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
    
    // Representation 3: Edge List (for weighted graphs)
    static class Edge {
        int src, dest, weight;
        
        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }
    
    static class GraphEdgeList {
        private List<Edge> edges;
        
        public GraphEdgeList() {
            this.edges = new ArrayList<>();
        }
        
        public void addEdge(int src, int dest, int weight) {
            edges.add(new Edge(src, dest, weight));
        }
        
        public void printGraph() {
            for (Edge edge : edges) {
                System.out.println(edge.src + " -> " + edge.dest + " (weight: " + edge.weight + ")");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Adjacency List ===");
        GraphAdjacencyList graph1 = new GraphAdjacencyList(5);
        graph1.addEdge(0, 1);
        graph1.addEdge(0, 2);
        graph1.addEdge(1, 3);
        graph1.addEdge(2, 4);
        graph1.printGraph();
        
        System.out.println("\n=== Adjacency Matrix ===");
        GraphAdjacencyMatrix graph2 = new GraphAdjacencyMatrix(5);
        graph2.addEdge(0, 1);
        graph2.addEdge(0, 2);
        graph2.addEdge(1, 3);
        graph2.addEdge(2, 4);
        graph2.printGraph();
        
        System.out.println("\n=== Edge List (Weighted) ===");
        GraphEdgeList graph3 = new GraphEdgeList();
        graph3.addEdge(0, 1, 5);
        graph3.addEdge(0, 2, 3);
        graph3.addEdge(1, 3, 2);
        graph3.printGraph();
        
        System.out.println("\nComparison:");
        System.out.println("Adjacency List: O(V + E) space, good for sparse graphs");
        System.out.println("Adjacency Matrix: O(V²) space, good for dense graphs");
        System.out.println("Edge List: O(E) space, good for weighted graphs");
    }
}

