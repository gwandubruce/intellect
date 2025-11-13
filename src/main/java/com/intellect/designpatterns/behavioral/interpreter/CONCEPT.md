# Interpreter Pattern - Language Translator

## 🎯 Mental Model

**Think of Interpreter Pattern as a Language Translator**

- You have sentences in a language (expressions)
- Interpreter translates them (evaluates expressions)
- Each word has meaning (terminal expression)
- Grammar rules combine words (non-terminal expression)
- Result is translated meaning (evaluated result)

## 📚 Core Concept

**Interpreter = Evaluate Language Expressions = Define Grammar and Interpret**

Defines a representation for a language's grammar and provides an interpreter to evaluate expressions in that language.

## 🧠 Memory Aids

- **"Interpreter = Language evaluator"** - evaluates expressions
- **"Grammar rules"** - defines language structure
- **"Terminal vs Non-terminal"** - words vs grammar rules
- **"Expression tree"** - tree structure of expressions

## 🎨 Visual Representation

```
        Expression: "3 + 5 * 2"
              │
        ┌─────┴─────┐
        │     +     │  ← Non-terminal (operation)
        └─────┬─────┘
              │
      ┌───────┼───────┐
      │               │
   "3" (terminal)  "*" (non-terminal)
                      │
                ┌─────┴─────┐
                │           │
             "5" (term)  "2" (term)
```

## 🔑 When to Use

- ✅ When you have a language to interpret
- ✅ When grammar is simple
- ✅ When efficiency is not critical
- ✅ When you want to represent grammar as classes
- ✅ When expressions form a tree structure

## 💡 Real-World Examples

- **SQL Parser**: Parse and evaluate SQL queries
- **Regular Expressions**: Match patterns
- **Mathematical Expressions**: Evaluate formulas
- **Query Languages**: Database query languages

## 🆚 Interpreter vs Compiler

- **Interpreter**: Evaluates expressions directly
- **Compiler**: Translates to another language first

