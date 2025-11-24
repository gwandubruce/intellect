# Template Method Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Template Method = Defines Algorithm Skeleton = Subclasses Fill Steps**

Defines the skeleton of an algorithm in a method, deferring some steps to subclasses. Template Method lets subclasses redefine certain steps without changing the algorithm's structure.

## 🧠 Memory Aids

- **"Template Method = Algorithm skeleton"**
- **"Fill in the blanks"** - base class defines structure, subclasses fill steps
- **"Recipe template"** - same steps, different ingredients

## 📊 Structure

```
AbstractClass → templateMethod() → abstractMethod1(), abstractMethod2()
```

## ✅ When to Use

- ✅ Algorithm with common steps
- ✅ Want to avoid code duplication
- ✅ Want to control algorithm structure
- ✅ Subclasses implement specific steps

## 🚫 When NOT to Use

- ❌ No common algorithm structure
- ❌ All steps are different
- ❌ Over-engineering

## 🔑 Key Points

1. **Template Method**: Defines algorithm structure
2. **Abstract Methods**: Must be implemented by subclasses
3. **Hook Methods**: Optional, can be overridden
4. **Code Reuse**: Common steps in base class

## 💡 Common Mistakes

1. **Making template method non-final**: Should be final
2. **No common steps**: All steps different
3. **Too many abstract methods**: Over-complicated

