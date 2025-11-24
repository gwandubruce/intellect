# Why Class Explosion for Behavior Combinations is Bad

## 🚫 Core Problems

### 1. **Class Explosion**
- **Problem**: Need class for every combination
- **Impact**: Exponential growth of classes
- **Example**: 3 features = 2^3 = 8 classes

### 2. **Static Behavior**
- **Problem**: Behavior fixed at compile time
- **Impact**: Can't add behavior at runtime
- **Example**: Can't add features dynamically

### 3. **Inflexible**
- **Problem**: Hard to combine features
- **Impact**: Need new class for each combination
- **Example**: Need MilkSugarCoffee, MilkWhipCoffee, etc.

### 4. **Code Duplication**
- **Problem**: Same code in multiple classes
- **Impact**: Violates DRY principle
- **Example**: Milk logic duplicated in all milk classes

## ✅ How Decorator Solves These

1. **No Class Explosion**: Decorators can be stacked
2. **Dynamic Behavior**: Add behavior at runtime
3. **Flexible**: Combine decorators in any order
4. **No Duplication**: Each decorator in one place

## 🎯 When to Use Decorator

- ✅ Need to add behavior dynamically
- ✅ Want to avoid class explosion
- ✅ Need flexible combinations
- ✅ Can't use inheritance

## 📊 Comparison

### Without Decorator (Class Explosion)
```
Coffee
MilkCoffee
SugarCoffee
WhipCoffee
MilkSugarCoffee
MilkWhipCoffee
SugarWhipCoffee
MilkSugarWhipCoffee
// 8 classes for 3 features!
```

### With Decorator (Stackable)
```
Coffee
MilkDecorator
SugarDecorator
WhipDecorator
// 4 classes, infinite combinations!
```

