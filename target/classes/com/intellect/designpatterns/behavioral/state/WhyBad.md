# Why If-Else Chains Based on State are Bad

## 🚫 Core Problems

### 1. **Complex Conditional Logic**
- **Problem**: Many if-else statements based on state
- **Impact**: Hard to read, maintain, extend
- **Example**: Large switch statement with all state logic

### 2. **State Logic Scattered**
- **Problem**: State behavior spread across code
- **Impact**: Hard to understand, modify
- **Example**: State logic in multiple methods

### 3. **Hard to Add New States**
- **Problem**: Must modify existing code to add states
- **Impact**: Violates Open/Closed Principle
- **Example**: Adding new state requires changing all conditionals

### 4. **No State Transition Control**
- **Problem**: Can't control state transitions
- **Impact**: Invalid transitions possible
- **Example**: Can transition to invalid states

## ✅ How State Solves These

1. **Encapsulated Logic**: Each state has its own behavior
2. **Centralized State Logic**: State logic in state classes
3. **Easy Extension**: Add new states without modifying existing
4. **Transition Control**: States can validate transitions

## 🎯 When to Use State

- ✅ Behavior depends on state
- ✅ Have many conditional statements based on state
- ✅ State transitions are complex
- ✅ Want to avoid if-else chains

## 📊 Comparison

### Without State (If-Else)
```java
// ❌ Complex conditional logic
if (state == IDLE) {
    // idle logic
} else if (state == HAS_MONEY) {
    // has money logic
} else if (state == DISPENSING) {
    // dispensing logic
}
```

### With State (Polymorphism)
```java
// ✅ State-specific behavior
currentState.insertCoin();
currentState.selectProduct();
```
