# Inheritance - The Family Tree Concept

## 🎯 Mental Model

**Think of Inheritance as a Family Tree.**

- Children inherit traits from parents (fields and methods)
- Children can have their own unique traits (additional fields/methods)
- Children can override parent behaviors (method overriding)
- "IS-A" relationship: A Dog IS-A Animal

## 📚 Core Concept

**Inheritance = Code Reuse + IS-A Relationship**

Inheritance allows a class (child/subclass) to inherit properties and behaviors from another class (parent/superclass), creating a hierarchical relationship.

## 🧠 Memory Aids

- **"IS-A relationship"** = Dog IS-A Animal, Car IS-A Vehicle
- **"extends"** = Child extends Parent (Java keyword)
- **"super"** = Refers to parent class (like "super parent")
- **"Inheritance = Reuse + Extend"** = Reuse parent code, extend with new features

## 🎨 Visual Representation

```
                    ┌─────────────────┐
                    │    Animal       │  ← Parent/Superclass
                    │  (name, age)    │
                    │  eat(), sleep() │
                    └────────┬────────┘
                             │ extends
                ┌────────────┼────────────┐
                │            │            │
        ┌───────┴────┐  ┌───┴────┐  ┌───┴────┐
        │    Dog     │  │  Cat   │  │  Bird  │  ← Children/Subclasses
        │  (breed)   │  │ (color)│  │ (wingspan)│
        │  bark()    │  │ meow() │  │ fly()  │
        └────────────┘  └────────┘  └────────┘

Dog IS-A Animal ✅
Cat IS-A Animal ✅
Bird IS-A Animal ✅
```

## 🔑 Key Concepts

### 1. **IS-A Relationship**
- Dog IS-A Animal (inheritance)
- NOT: Dog HAS-A Tail (composition)
- Test: "Is a Dog an Animal?" → Yes = Inheritance

### 2. **Code Reuse**
- Parent class defines common behavior
- Child classes inherit and don't repeat code
- DRY principle: Don't Repeat Yourself

### 3. **Method Overriding**
- Child class can override parent methods
- Same method signature, different implementation
- Use `@Override` annotation

### 4. **super Keyword**
- `super.method()` - Call parent method
- `super.field` - Access parent field
- `super()` - Call parent constructor

## 📊 Inheritance Hierarchy Example

```
                    Vehicle
                  (speed, fuel)
                  start(), stop()
                       │
        ┌──────────────┼──────────────┐
        │              │              │
      Car            Bike          Truck
   (doors)        (gears)       (cargo)
   honk()        pedal()      loadCargo()
```

## 🎯 When to Use Inheritance

- ✅ When you have an IS-A relationship
- ✅ When multiple classes share common behavior
- ✅ When you want code reuse
- ✅ When you need polymorphism (runtime behavior)

## 🚫 When NOT to Use Inheritance

- ❌ For HAS-A relationships (use composition)
- ❌ Just to reuse code (consider composition)... do not use inheritance just to reuse code, instead use composition
- ❌ When relationship is weak (prefer composition)...when relationship is weak use composition
- ❌ Multiple inheritance (Java doesn't support - use interfaces)

## 🔍 Key Java Rules

1. **Single Inheritance**: A class can extend only ONE parent class
2. **Multiple Levels**: Can have grandparent → parent → child
3. **Object Class**: All classes inherit from `Object` (implicitly)
4. **Constructor Chaining**: Child constructor must call parent constructor
5. **Access Modifiers**: Child can access `protected` and `public` members

## 🚫 Common Interview Questions

1. **What is inheritance?** → "Child class inherits from parent class, IS-A relationship"
2. **What's the difference between extends and implements?** → "extends = inheritance, implements = interface"
3. **Can Java have multiple inheritance?** → "No for classes, yes for interfaces"
4. **What is method overriding?** → "Child class provides its own implementation of parent method"
5. **What is the super keyword?** → "Refers to parent class, used to call parent methods/constructors"

## 💡 Real-World Analogy

**Animal Kingdom:**
- Animal (parent): name, age, eat(), sleep()
- Dog (child): inherits name, age, eat(), sleep() + adds breed, bark()
- Cat (child): inherits name, age, eat(), sleep() + adds color, meow()

**Banking System:**
- Account (parent): accountNumber, balance, deposit(), withdraw()
- SavingsAccount (child): inherits all + adds interestRate, calculateInterest()
- CheckingAccount (child): inherits all + adds overdraftLimit, checkOverdraft()

## 🎓 Memory Techniques

1. **Visualize the hierarchy** - Draw the tree
2. **IS-A test** - "Is X a Y?" → Yes = inheritance
3. **Think of real families** - Children inherit traits from parents
4. **Remember "extends"** - Child extends Parent

