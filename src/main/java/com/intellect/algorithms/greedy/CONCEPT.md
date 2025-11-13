# Greedy Algorithms

## 🎯 Mental Model

**Think of Greedy as "Dessert First"**

- Make best choice at each step
- Hope it leads to global optimum
- Like eating dessert first because it's best now

## 📚 Core Concept

**Greedy = Local Optimal Choice at Each Step**

Makes the locally optimal choice at each stage, hoping to find a global optimum.

## 🧠 Memory Aids

- **"Greedy = Dessert first"** - best choice now
- **"Local optimal"** - best at each step
- **"Hope for global optimal"** - may not always work

## 🔑 Key Properties

1. **Greedy Choice Property**: Local optimal leads to global optimal
2. **Optimal Substructure**: Optimal solution contains optimal subproblems
3. **No Backtracking**: Once choice is made, don't reconsider

## 📊 Common Problems

- Activity Selection
- Fractional Knapsack
- Minimum Spanning Tree (Kruskal, Prim)
- Huffman Coding
- Coin Change (greedy version)

## ⚠️ When Greedy Works

- ✅ Problem has greedy choice property
- ✅ Optimal substructure exists
- ✅ Local optimal = global optimal

## ⚠️ When Greedy Fails

- ❌ 0-1 Knapsack (greedy doesn't work)
- ❌ Coin change (greedy may not find minimum coins)

