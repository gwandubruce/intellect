# Proxy Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Proxy = Control Access to Object = Surrogate**

Provides a surrogate or placeholder for another object to control access to it.

## 🧠 Memory Aids

- **"Proxy = Surrogate"**
- **"Bank teller"** - controls access to vault
- **"Lazy loading"**

## 📊 Structure

```
Client → Proxy → Real Subject
```

## ✅ When to Use

- ✅ Need lazy loading
- ✅ Need access control
- ✅ Need caching
- ✅ Need remote access

## 🚫 When NOT to Use

- ❌ Object creation is cheap
- ❌ No need for access control
- ❌ Over-engineering

## 🔑 Key Points

1. **Access Control**: Controls access to real object
2. **Lazy Loading**: Creates object only when needed
3. **Caching**: Caches expensive operations
4. **Same Interface**: Proxy implements same interface

## 🆚 Proxy vs Decorator

- **Proxy**: Controls access, manages lifecycle
- **Decorator**: Adds behavior, doesn't control access

