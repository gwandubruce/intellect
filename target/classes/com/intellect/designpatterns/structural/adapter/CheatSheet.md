# Adapter Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Adapter = Makes Incompatible Interfaces Work Together**

Allows objects with incompatible interfaces to collaborate by wrapping one object to match the interface expected by another.

## 🧠 Memory Aids

- **"Adapter = Power adapter"** - converts one plug to another
- **"Wrapper pattern"** - wraps incompatible interface
- **"Translator"** - translates between interfaces

## 📊 Structure

```
Client → Adapter → Adaptee (incompatible)
```

## ✅ When to Use

- ✅ Need to use existing class with incompatible interface
- ✅ Integrating third-party libraries
- ✅ Working with legacy code
- ✅ Want to reuse classes without modifying them

## 🚫 When NOT to Use

- ❌ Can modify the incompatible class
- ❌ Simple interface mismatch
- ❌ Over-engineering

## 🔑 Key Points

1. **Interface Translation**: Converts one interface to another
2. **Wrapper**: Wraps incompatible object
3. **Reuse**: Reuses existing classes
4. **No Modification**: Doesn't modify adaptee

## 🆚 Adapter vs Decorator

- **Adapter**: Changes interface
- **Decorator**: Adds behavior, same interface

