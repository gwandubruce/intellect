# Why Telescoping Constructors are Bad

## 🚫 Core Problems

### 1. **Hard to Read**
- **Problem**: `new Pizza("Large", "Thin", "marinara", true, toppings)` - what do these mean?
- **Impact**: Must look at constructor signature to understand parameters
- **Solution**: Builder methods are self-documenting: `.size("Large").crust("Thin")`

### 2. **Error-Prone**
- **Problem**: Easy to pass parameters in wrong order
- **Impact**: Runtime errors or incorrect object state
- **Example**: `new Pizza("Thin", "Large", ...)` - size and crust swapped!

### 3. **Inflexible**
- **Problem**: Can't skip optional parameters in the middle
- **Impact**: Must pass all parameters, even if you want defaults
- **Example**: Want size, crust, toppings? Must also pass sauce and cheese

### 4. **Constructor Explosion**
- **Problem**: Need many constructors for different parameter combinations
- **Impact**: Code becomes unmaintainable as parameters grow
- **Math**: With 5 optional parameters, need 2^5 = 32 constructors!

### 5. **Not Self-Documenting**
- **Problem**: Code doesn't explain what each parameter means
- **Impact**: Harder to understand and maintain
- **Comparison**: 
  - Bad: `new Pizza("Large", "Thin", "marinara", true, toppings)`
  - Good: `new Pizza.Builder("Large", "Thin").sauce("marinara").cheese(true).toppings(...).build()`

## ✅ How Builder Solves These

1. **Self-Documenting**: Method names explain what each parameter is
2. **Type-Safe**: Can't pass parameters in wrong order
3. **Flexible**: Can set any combination of optional parameters
4. **Single Builder**: One builder handles all combinations
5. **Readable**: Code reads like natural language

## 🎯 When to Use Builder

- ✅ Object has 4+ optional parameters
- ✅ Want self-documenting code
- ✅ Want immutable objects
- ✅ Complex construction process
- ✅ Need different object representations

## 🚫 When NOT to Use

- ❌ Object has few parameters (1-3) - use constructor
- ❌ All parameters are required - use constructor
- ❌ Simple object creation - over-engineering
- ❌ Object is mutable - builder pattern is for immutability

## 📊 Comparison

### Without Builder (Telescoping Constructors)
```java
// ❌ Hard to read, error-prone
Pizza p = new Pizza("Large", "Thin", "marinara", true, toppings);
```

### With Builder
```java
// ✅ Self-documenting, flexible
Pizza p = new Pizza.Builder("Large", "Thin")
    .sauce("marinara")
    .cheese(true)
    .toppings("pepperoni", "mushrooms")
    .build();
```

