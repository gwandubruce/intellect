# Factory Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Factory = Creates Objects = Hides Creation Logic**

Creates objects without specifying the exact class of object that will be created.

## 🧠 Memory Aids

- **"Factory = Creates objects"**
- **"Restaurant kitchen"** - you order, factory creates
- **"Hide creation logic"**

## 📊 Structure

```
Client → Factory.create() → Product
```

## ✅ When to Use

- ✅ Object creation is complex
- ✅ Want to decouple creation from usage
- ✅ Don't know exact type at compile time
- ✅ Need to support multiple product types

## 🚫 When NOT to Use

- ❌ Simple object creation
- ❌ Only one product type
- ❌ Over-engineering

## 🔑 Key Points

1. **Factory Method**: Creates objects based on input
2. **Decoupling**: Client doesn't know concrete classes
3. **Centralized**: Creation logic in one place
4. **Extensible**: Easy to add new types

## 💡 Common Mistakes

1. **Over-engineering**: Using for simple cases
2. **Wrong pattern**: Use Abstract Factory for families
3. **Tight coupling**: Factory knows all concrete classes

