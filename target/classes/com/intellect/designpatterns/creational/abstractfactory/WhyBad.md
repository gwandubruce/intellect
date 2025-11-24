# Why the Bad Example is Problematic

## 🚫 Core Problems

### 1. **No Family Consistency Guarantee**
- **Problem**: Nothing prevents creating mismatched sets (modern sofa + vintage table)
- **Impact**: Objects that should work together don't match
- **Real-world**: Like having Windows buttons with Mac menus - they don't work together

### 2. **Tight Coupling**
- **Problem**: Client code directly depends on concrete classes (`new ModernSofa()`)
- **Impact**: Changing implementations requires changing client code
- **Violation**: Breaks Dependency Inversion Principle (depend on abstractions, not concretions)

### 3. **Hard to Switch Families**
- **Problem**: To switch from modern to vintage, must change multiple lines
- **Impact**: Error-prone and time-consuming
- **Example**: Changing 3 lines vs changing 1 factory reference

### 4. **Client Knows Too Much**
- **Problem**: Client must know all concrete classes and their relationships
- **Impact**: Violates encapsulation and increases complexity
- **Result**: Client code becomes harder to maintain

### 5. **No Runtime Family Switching**
- **Problem**: Can't easily switch entire families at runtime
- **Impact**: Less flexible design
- **Use Case**: Can't switch UI themes dynamically

## ✅ How Abstract Factory Solves These

1. **Family Consistency**: Factory ensures all objects match
2. **Loose Coupling**: Client depends on abstract factory interface
3. **Easy Switching**: Change one factory reference to switch entire family
4. **Encapsulation**: Client doesn't know concrete classes
5. **Runtime Flexibility**: Can switch families at runtime

## 🎯 When to Use Abstract Factory

- ✅ Need families of related objects
- ✅ Objects must be compatible (same theme, same OS)
- ✅ Want to switch entire families easily
- ✅ Want to ensure consistency

## 🚫 When NOT to Use

- ❌ Only need single objects (use Factory Pattern instead)
- ❌ Objects don't need to work together
- ❌ Simple object creation (over-engineering)
- ❌ Only one family of objects (no need for abstraction)

