# Why Direct Communication Between Many Objects is Bad

## 🚫 Core Problems

### 1. **High Coupling**
- **Problem**: Objects know about each other directly
- **Impact**: Hard to change, test, maintain
- **Example**: Each object has references to all other objects

### 2. **Complex Communication**
- **Problem**: Many-to-many communication paths
- **Impact**: Hard to understand, debug
- **Example**: N objects = N×(N-1) communication paths

### 3. **Hard to Maintain**
- **Problem**: Communication logic scattered
- **Impact**: Changes require updating multiple objects
- **Example**: Adding new object requires updating all existing objects

### 4. **No Centralized Control**
- **Problem**: Can't control communication centrally
- **Impact**: Hard to add logging, validation, etc.
- **Example**: No way to intercept or modify messages

## ✅ How Mediator Solves These

1. **Reduced Coupling**: Objects only know mediator
2. **Centralized Communication**: All through mediator
3. **Easy Maintenance**: Communication logic in one place
4. **Centralized Control**: Can add cross-cutting concerns

## 🎯 When to Use Mediator

- ✅ Many objects communicate with each other
- ✅ Want to reduce coupling
- ✅ Want centralized communication
- ✅ Communication logic is complex

## 📊 Comparison

### Without Mediator (High Coupling)
```
Object1 ↔ Object2
Object1 ↔ Object3
Object2 ↔ Object3
// N×(N-1) communication paths
```

### With Mediator (Low Coupling)
```
Object1 → Mediator ← Object2
Object3 → Mediator
// All communication through mediator
```
