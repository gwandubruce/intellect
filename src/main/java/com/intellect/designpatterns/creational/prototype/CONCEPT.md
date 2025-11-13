# Prototype Pattern - Cloning a Document Template

## 🎯 Mental Model

**Think of Prototype Pattern as Cloning a Document Template**

- You have a perfect resume template (prototype)
- Instead of creating a new resume from scratch, you clone the template
- You customize the clone (change name, experience, skills)
- Original template remains unchanged (can clone again later)
- Much faster than creating from scratch

## 📚 Core Concept

**Prototype = Clone Existing Objects = Copy Instead of Create**

Creates new objects by cloning existing instances (prototypes) rather than creating them from scratch.

## 🧠 Memory Aids

- **"Prototype = Clone existing object"**
- **"Like photocopying"** - copy a document template
- **"Faster than creating from scratch"** - cloning is cheaper
- **"Template pattern"** - start with template, customize copy

## 🎨 Visual Representation

```
    Original Object (Prototype)
          │
          │ clone()
          ▼
    ┌─────────────┐
    │   Clone 1   │  ← Customized copy
    └─────────────┘
          │
          │ clone()
          ▼
    ┌─────────────┐
    │   Clone 2   │  ← Another customized copy
    └─────────────┘
    
    Original remains unchanged!
```

## 🔑 When to Use

- ✅ When object creation is expensive (database queries, network calls)
- ✅ When you want to avoid subclassing for object creation
- ✅ When objects have many possible configurations
- ✅ When you need to create objects at runtime
- ✅ When you want to hide object creation complexity

## 💡 Real-World Examples

- **Game Sprites**: Clone enemy sprites instead of creating new ones
- **Document Templates**: Clone resume template, customize for each job
- **Database Records**: Clone existing record, modify fields
- **Configuration Objects**: Clone default config, customize per environment

## 🆚 Prototype vs Factory

- **Factory**: Creates new objects from scratch using constructors
- **Prototype**: Clones existing objects (faster, preserves state)

## ⚠️ Shallow vs Deep Copy

- **Shallow Copy**: Copies object, but references point to same objects
- **Deep Copy**: Copies object and all nested objects recursively
- **Prototype usually needs Deep Copy** to avoid shared state

