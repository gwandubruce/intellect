# Facade Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Facade = Simple Interface to Complex Subsystem**

Provides a unified interface to a set of interfaces in a subsystem. Facade defines a higher-level interface that makes the subsystem easier to use.

## 🧠 Memory Aids

- **"Facade = Simple interface"** - like hotel reception
- **"Unified API"** - one interface for many subsystems
- **"Hides complexity"**

## 📊 Structure

```
Client → Facade → Subsystem1, Subsystem2, Subsystem3
```

## ✅ When to Use

- ✅ Need simple interface to complex subsystem
- ✅ Want to hide subsystem complexity
- ✅ Need unified API
- ✅ Want to decouple client from subsystem

## 🚫 When NOT to Use

- ❌ Subsystem is simple
- ❌ Need direct access to subsystems
- ❌ Over-engineering

## 🔑 Key Points

1. **Simplification**: Hides complex subsystem
2. **Unified Interface**: Single entry point
3. **Decoupling**: Client doesn't know subsystems
4. **No New Functionality**: Just simplifies interface

## 🆚 Facade vs Adapter

- **Facade**: Simplifies interface, multiple subsystems
- **Adapter**: Changes interface, one adaptee

