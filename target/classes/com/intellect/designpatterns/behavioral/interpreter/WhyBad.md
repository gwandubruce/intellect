# Why Hard-coded Expression Evaluation is Bad

## 🚫 Core Problems

### 1. **Not Extensible**
- **Problem**: Can't add new operations easily
- **Impact**: Must modify existing code
- **Example**: Adding division requires modifying evaluate() method

### 2. **Hard-coded Logic**
- **Problem**: Parsing logic mixed with evaluation
- **Impact**: Hard to maintain, test, and understand
- **Example**: String splitting and parsing in same method

### 3. **Violates Open/Closed Principle**
- **Problem**: Must modify to add features
- **Impact**: Open for modification, not extension
- **Example**: Can't add new operations without changing code

### 4. **No Grammar Representation**
- **Problem**: Can't represent complex expressions
- **Impact**: Limited to simple expressions
- **Example**: Can't handle parentheses, nested expressions

### 5. **Error-Prone**
- **Problem**: String parsing is fragile
- **Impact**: Easy to break with edge cases
- **Example**: Whitespace, multiple operators, parentheses

## ✅ How Interpreter Solves These

1. **Extensible**: Add new operations as new classes
2. **Separation**: Grammar representation separate from evaluation
3. **Open/Closed**: Open for extension, closed for modification
4. **Grammar Representation**: Can represent complex expressions as tree
5. **Type-Safe**: Compile-time checking, not string parsing

## 🎯 When to Use Interpreter

- ✅ Have a language to interpret
- ✅ Grammar is simple
- ✅ Efficiency is not critical
- ✅ Want to represent grammar as classes
- ✅ Expressions form a tree structure

## 🚫 When NOT to Use

- ❌ Grammar is complex (use parser generator)
- ❌ Performance is critical (use compiler)
- ❌ Language changes frequently
- ❌ Over-engineering for simple cases

## 📊 Comparison

### Without Interpreter (Hard-coded)
```java
// ❌ Hard-coded, not extensible
if (expression.contains("+")) {
    // parse and evaluate
} else if (expression.contains("-")) {
    // parse and evaluate
}
```

### With Interpreter (Grammar as Classes)
```java
// ✅ Extensible, grammar as classes
Expression expr = new Add(new Number(3), new Number(5));
int result = expr.interpret();
```

