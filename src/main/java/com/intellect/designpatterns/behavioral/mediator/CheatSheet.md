# Mediator Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Mediator = Centralizes Communication = Reduces Coupling**

Defines an object that encapsulates how a set of objects interact. Mediator promotes loose coupling by keeping objects from referring to each other explicitly.

## 🧠 Memory Aids

- **"Mediator = Centralized communication"**
- **"Air traffic control"** - coordinates planes
- **"Chat room"** - users communicate through room

## 📊 Structure

```
Colleague1, Colleague2, Colleague3 → Mediator
```

## ✅ When to Use

- ✅ Many objects communicate with each other
- ✅ Want to reduce coupling
- ✅ Want centralized communication
- ✅ Communication logic is complex

## 🚫 When NOT to Use

- ❌ Simple one-to-one communication
- ❌ Objects don't need to communicate
- ❌ Over-engineering

## 🔑 Key Points

1. **Centralized Communication**: All communication through mediator
2. **Reduced Coupling**: Objects don't know each other
3. **Single Point of Control**: Mediator coordinates
4. **Easy to Extend**: Add new colleagues easily

## 🆚 Mediator vs Observer

- **Mediator**: Many-to-many, centralized
- **Observer**: One-to-many, distributed

