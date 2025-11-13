# Builder Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Builder = Step-by-Step Construction = Flexible Object Creation**

Separates the construction of a complex object from its representation, allowing the same construction process to create different representations.

## 🧠 Memory Aids

- **"Builder = Step by step"** - like building a house
- **"Fluent interface"** - chain method calls
- **"Avoids telescoping constructors"**

## 📊 Structure

```
Builder → Step by step → build() → Product
```

## ✅ When to Use

- ✅ Object has many optional parameters
- ✅ Want to avoid telescoping constructors
- ✅ Want immutable objects
- ✅ Complex construction process

## 🚫 When NOT to Use

- ❌ Object has few parameters
- ❌ All parameters required
- ❌ Simple object creation

## 🔑 Key Points

1. **Fluent Interface**: Method chaining
2. **Step-by-Step**: Build incrementally
3. **Validation**: In build() method
4. **Immutable**: Final object is immutable

## 💡 Common Mistakes

1. **Not returning self**: Can't chain methods
2. **No validation**: Invalid objects created
3. **Mutable builder**: Should be mutable until build()

