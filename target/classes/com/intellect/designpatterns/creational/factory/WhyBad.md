# Why Direct Instantiation is Bad (When Factory is Needed)

## 🚫 Core Problems

### 1. **Tight Coupling**
- **Problem**: Client depends on concrete classes
- **Impact**: Hard to change, violates DIP
- **Example**: `new MySQLConnection()` - client knows MySQL

### 2. **Complex Creation Logic Scattered**
- **Problem**: Creation logic spread across codebase
- **Impact**: Hard to maintain, duplicate code
- **Example**: Complex initialization repeated everywhere

### 3. **Hard to Extend**
- **Problem**: Adding new types requires changing client code
- **Impact**: Violates Open/Closed Principle
- **Example**: Adding PostgreSQL requires changing all clients

### 4. **No Centralized Control**
- **Problem**: Can't control object creation centrally
- **Impact**: Can't add validation, caching, etc.
- **Example**: No way to validate or cache connections

## ✅ How Factory Solves These

1. **Loose Coupling**: Client depends on interface
2. **Centralized Logic**: Creation in one place
3. **Easy Extension**: Add types without changing client
4. **Control**: Can add validation, caching, etc.

## 🎯 When to Use Factory

- ✅ Complex object creation
- ✅ Want to decouple
- ✅ Multiple product types
- ✅ Need centralized control

