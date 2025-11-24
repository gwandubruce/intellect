# Decorator Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Decorator = Adds Behavior Dynamically = Wrapper Pattern**

Attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.

## 🧠 Memory Aids

- **"Decorator = Adds behavior"** - like adding toppings to pizza
- **"Wrapper pattern"** - wraps object to add behavior
- **"Stackable"** - decorators can be stacked

## 📊 Structure

```
Component → Decorator → Decorator → Decorator
```

## ✅ When to Use

- ✅ Need to add behavior dynamically
- ✅ Want to avoid class explosion
- ✅ Need flexible combinations
- ✅ Can't use inheritance

## 🚫 When NOT to Use

- ❌ Simple behavior addition
- ❌ Can use inheritance
- ❌ Over-engineering

## 🔑 Key Points

1. **Dynamic Behavior**: Add behavior at runtime
2. **Stackable**: Decorators can be stacked
3. **Same Interface**: Decorator implements same interface
4. **Composition**: Uses composition, not inheritance

## 🆚 Decorator vs Inheritance

- **Decorator**: Runtime behavior addition, flexible
- **Inheritance**: Compile-time, less flexible

