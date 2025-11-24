# Interpreter Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Interpreter = Evaluate Language Expressions**

Defines a representation for a language's grammar and provides an interpreter to evaluate expressions in that language.

## 🧠 Memory Aids

- **"Interpreter = Language evaluator"**
- **"Grammar rules"**
- **"Expression tree"**

## 📊 Structure

```
Expression → Terminal, Non-terminal
```

## ✅ When to Use

- ✅ Have a language to interpret
- ✅ Grammar is simple
- ✅ Efficiency is not critical
- ✅ Want to represent grammar as classes

## 🚫 When NOT to Use

- ❌ Grammar is complex (use parser generator)
- ❌ Performance is critical (use compiler)
- ❌ Over-engineering

## 🔑 Key Points

1. **Grammar Representation**: Grammar as classes
2. **Expression Tree**: Tree structure
3. **Recursive Evaluation**: Recursive interpretation
4. **Terminal/Non-terminal**: Words vs rules

## 💡 Common Mistakes

1. **Over-engineering**: Using for simple parsing
2. **Complex grammar**: Should use parser generator
3. **Performance**: Not suitable for performance-critical code

