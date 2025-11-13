# Template Method Pattern - Recipe Template

## 🎯 Mental Model

**Think of Template Method as a Recipe Template**

- Recipe defines steps (template method) // recipe defines steps   // fixed steps + variable steps // define algorithmn skeleton, let others/subclasses customize steps
- Some steps are fixed (boil water)
- Some steps vary (add ingredients)
- Subclasses customize variable steps

## 📚 Core Concept

**Template Method = Define Algorithm Skeleton, Let Subclasses Customize Steps**

Defines the skeleton of an algorithm in a method, deferring some steps to subclasses. Hook methods are the customisable steps

## 🧠 Memory Aids

- **"Template Method = Recipe template"** - fixed steps, variable steps
- **"Algorithm skeleton"** - structure defined, details vary
- **"Hook methods"** - customizable steps

## 🔑 When to Use

- ✅ When you have algorithm with fixed and variable steps
- ✅ When you want to avoid code duplication
- ✅ When you want to control algorithm structure
- ✅ When subclasses should customize specific steps

