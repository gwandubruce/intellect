# Prototype Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Prototype = Clone Existing Objects = Copy Instead of Create**

Creates new objects by cloning existing instances (prototypes) rather than creating them from scratch.

## 🧠 Memory Aids

- **"Prototype = Clone existing object"**
- **"Like photocopying"** - copy a document template
- **"Faster than creating from scratch"**

## 📊 Structure

```
Prototype → clone() → New Instance
```

## ✅ When to Use

- ✅ Object creation is expensive
- ✅ Want to avoid subclassing
- ✅ Need templates
- ✅ Objects have many configurations

## 🚫 When NOT to Use

- ❌ Object creation is cheap
- ❌ Objects are all unique
- ❌ Simple object creation

## 🔑 Key Points

1. **Clone Method**: Implement clone() or copy()
2. **Deep Copy**: Clone nested objects too
3. **Template**: Original remains unchanged
4. **Performance**: Faster than creating from scratch

## ⚠️ Shallow vs Deep Copy

- **Shallow**: Copies object, references point to same objects
- **Deep**: Copies object and all nested objects

