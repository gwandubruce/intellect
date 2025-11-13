# Visitor Pattern - Tax Inspector Visiting Businesses

## 🎯 Mental Model

**Think of Visitor Pattern as a Tax Inspector**

- Tax inspector (visitor) visits different businesses (elements)
- Each business has different structure (different element types)
- Inspector performs same operation (calculate tax) but differently for each
- Inspector doesn't modify businesses, just visits and calculates
- New inspector? Just add new visitor, don't change businesses

## 📚 Core Concept

**Visitor = Separate Algorithm from Structure = Operations on Object Structure**

Represents an operation to be performed on elements of an object structure, letting you define new operations without changing element classes.

## 🧠 Memory Aids

- **"Visitor = Separate algorithm from structure"** - operations separate from data
- **"Tax inspector"** - visits different businesses
- **"Double dispatch"** - visitor + element = operation
- **"Open/Closed"** - open for new visitors, closed for element changes

## 🎨 Visual Representation

```
        Visitor
          │
          │ visit(element)
          ▼
    ┌─────────────┐
    │   Element   │
    └──────┬──────┘
           │
      ┌────┴────┐
      │         │
   Element A Element B
      │         │
      └────┬────┘
           │
    accept(visitor)
```

## 🔑 When to Use

- ✅ When you have stable object structure
- ✅ When you need many operations on structure
- ✅ When operations should be separate from structure
- ✅ When you want to add operations without modifying classes
- ✅ When structure classes rarely change

## 💡 Real-World Examples

- **AST Traversal**: Different visitors (pretty printer, type checker, optimizer)
- **Document Processing**: Different visitors (renderer, validator, exporter)
- **Compiler**: Different visitors (code generator, optimizer, analyzer)

## 🆚 Visitor vs Strategy

- **Visitor**: Operations on object structure, double dispatch
- **Strategy**: Algorithm selection, single dispatch

