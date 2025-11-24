# Why If-Else Chains for Algorithms are Bad

## 🚫 Core Problems

### 1. **Violates Open/Closed Principle**
- **Problem**: Must modify code to add new algorithm
- **Impact**: Open for modification, not extension
- **Example**: Adding new payment method requires changing if-else

### 2. **Hard to Maintain**
- **Problem**: All algorithms in one place
- **Impact**: Hard to understand and modify
- **Example**: Large if-else chain with many conditions

### 3. **No Runtime Flexibility**
- **Problem**: Algorithm selection at compile time
- **Impact**: Can't change algorithm at runtime
- **Example**: Can't switch payment method dynamically

### 4. **Tight Coupling**
- **Problem**: Context knows all algorithms
- **Impact**: Hard to test, violates DIP
- **Example**: Context depends on concrete algorithm classes

## ✅ How Strategy Solves These

1. **Open/Closed**: Add new strategies without modifying context
2. **Maintainable**: Each strategy in separate class
3. **Runtime Flexibility**: Switch strategies at runtime
4. **Loose Coupling**: Context depends on Strategy interface

## 🎯 When to Use Strategy

- ✅ Multiple algorithms
- ✅ Want to switch at runtime
- ✅ Want to avoid if-else
- ✅ Algorithms should be interchangeable

## 📊 Comparison

### Without Strategy (If-Else)
```java
// ❌ Hard to extend, violates Open/Closed
if (type.equals("credit")) {
    // credit card logic
} else if (type.equals("paypal")) {
    // PayPal logic
} else {
    // default logic
}
```

### With Strategy (Polymorphism)
```java
// ✅ Easy to extend, follows Open/Closed
context.setStrategy(new CreditCardStrategy());
context.execute();
```

