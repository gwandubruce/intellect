# Spring Security

## 🎯 Mental Model

**Think of Spring Security as a Bouncer at a Club**

- Checks credentials (authentication)
- Checks permissions (authorization)
- Allows or denies entry based on rules

## 📚 Core Concepts

### Authentication
**"Who you are"** - Verifying identity
- Username/password
- JWT tokens
- OAuth2

### Authorization
**"What you can do"** - Checking permissions
- Role-based access
- Permission-based access
- Method-level security

## 🧠 Memory Aids

- **"Authentication = Who"** - identity verification
- **"Authorization = What"** - permission checking
- **"Bouncer"** - checks before allowing entry

## 🔑 Key Components

- SecurityFilterChain: Security rules
- UserDetailsService: Loads user info
- PasswordEncoder: Encrypts passwords
- AuthenticationProvider: Authenticates users

