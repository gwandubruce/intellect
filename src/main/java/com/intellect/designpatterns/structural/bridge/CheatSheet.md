# Bridge Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Bridge = Separates Abstraction from Implementation**

Decouples an abstraction from its implementation so that the two can vary independently.

## 🧠 Memory Aids

- **"Bridge = Separates abstraction from implementation"**
- **"Universal remote"** - one remote works with many devices
- **"Two hierarchies"** - abstraction and implementation

## 📊 Structure

```
Abstraction → Implementation
```

## ✅ When to Use

- ✅ Want to avoid permanent binding
- ✅ Both should be extensible
- ✅ Have class explosion problem
- ✅ Want to hide implementation details

## 🚫 When NOT to Use

- ❌ Abstraction and implementation won't vary
- ❌ Simple one-to-one relationship
- ❌ Over-engineering

## 🔑 Key Points

1. **Two Hierarchies**: Abstraction and Implementation
2. **Runtime Binding**: Can combine at runtime
3. **No Class Explosion**: N+M instead of N×M
4. **Independence**: Vary independently

## 🆚 Bridge vs Adapter

- **Bridge**: Design-time separation
- **Adapter**: After-design adaptation

