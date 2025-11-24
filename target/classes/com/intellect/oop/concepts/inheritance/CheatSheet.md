# Inheritance - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Inheritance = IS-A Relationship + Code Reuse**

Child class inherits from parent class, creating hierarchical relationships.

## 🧠 Memory Aids

- **"IS-A relationship"** = Dog IS-A Animal
- **"extends"** = Child extends Parent
- **"super"** = Refers to parent class
- **"Inheritance = Reuse + Extend"**

## 📊 Quick Reference

| Concept | Syntax | Example |
|---------|--------|---------|
| Extend class | `class Child extends Parent` | `class Dog extends Animal` |
| Call parent constructor | `super(args)` | `super(name, age)` |
| Call parent method | `super.method()` | `super.eat()` |
| Override method | `@Override method()` | `@Override void makeSound()` |
| Access parent field | `super.field` | `super.name` |

## ✅ Best Practices

- [ ] Use inheritance only for IS-A relationships
- [ ] Keep hierarchies shallow (2-3 levels)
- [ ] Use `@Override` annotation
- [ ] Call `super()` in constructor
- [ ] Follow Liskov Substitution Principle
- [ ] Prefer composition over inheritance

## 🚫 Common Mistakes

| Mistake | Fix |
|---------|-----|
| Inheritance for HAS-A | Use composition |
| Deep hierarchies | Keep shallow, use interfaces |
| Breaking LSP | Ensure substitutability |
| No super() call | Call parent constructor |

## 🎯 Decision Tree

```
Need code reuse?
├─ IS-A relationship?
│  ├─ Yes → Use inheritance
│  └─ No → Use composition
│
└─ Need multiple behaviors?
   └─ Use interfaces
```

## 💡 Key Points

- Single inheritance only (one parent class)
- Multiple interface implementation allowed
- All classes inherit from Object
- Constructor chaining required
- Protected = accessible to subclasses

