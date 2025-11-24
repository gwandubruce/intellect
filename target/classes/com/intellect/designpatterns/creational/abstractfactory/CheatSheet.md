# Abstract Factory Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Abstract Factory = Factory of Factories = Creates Families of Related Objects**

Provides an interface for creating families of related or dependent objects without specifying their concrete classes.

## 🧠 Memory Aids

- **"Abstract Factory = Factory of Factories"**
- **"Creates matching sets"** - furniture showroom
- **"UI theme factory"** - matching button, window, menu

## 📊 Structure

```
AbstractFactory → ConcreteFactory → Family of Products
```

## ✅ When to Use

- ✅ Need families of related objects
- ✅ Objects must be compatible
- ✅ Want to switch entire families
- ✅ Want to ensure consistency

## 🚫 When NOT to Use

- ❌ Only need single objects (use Factory)
- ❌ Objects don't need to work together
- ❌ Simple object creation

## 🔑 Key Points

1. **Family Creation**: Creates sets of related objects
2. **Consistency**: Ensures objects work together
3. **Easy Switching**: Change factory to switch family
4. **Extensible**: Add new families easily

## 🆚 Factory vs Abstract Factory

- **Factory**: Creates one type of object
- **Abstract Factory**: Creates families of related objects

