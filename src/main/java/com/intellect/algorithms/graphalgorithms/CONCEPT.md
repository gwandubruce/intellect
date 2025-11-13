# Graph Algorithms

## 🎯 Mental Models

### BFS (Breadth-First Search)
**Analogy: Ripples in water - explore level by level**
- Uses queue (FIFO)
- Explores all neighbors before going deeper
- Finds shortest path in unweighted graph

### DFS (Depth-First Search)
**Analogy: Maze exploration - go deep into one path**
- Uses stack (LIFO) or recursion
- Explores one path completely before backtracking
- Useful for path finding, cycle detection

### Dijkstra's Algorithm
**Analogy: GPS navigation - always take shortest known path first**
- Finds shortest path in weighted graph
- Uses priority queue
- Greedy algorithm

## 📊 Time Complexity

| Algorithm | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| BFS | O(V + E) | O(V) |
| DFS | O(V + E) | O(V) |
| Dijkstra | O((V + E) log V) | O(V) |

## 🔑 When to Use

- **BFS**: Shortest path (unweighted), level-order traversal
- **DFS**: Path finding, cycle detection, topological sort
- **Dijkstra**: Shortest path (weighted, non-negative)

