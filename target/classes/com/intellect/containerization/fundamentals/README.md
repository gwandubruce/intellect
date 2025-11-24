# Containerization Fundamentals

## Overview

Core concepts and best practices for Docker containerization.

## Topics Covered

### 1. Docker Basics
- **Image**: Blueprint/template for containers
- **Container**: Running instance of an image
- **Layer**: Each Dockerfile instruction creates a layer
- **Registry**: Repository for storing images
- **Dockerfile**: Instructions to build an image

### 2. Dockerfile Best Practices
- Layer ordering for caching
- Minimizing layers
- Using .dockerignore
- Security best practices
- Health checks
- Environment variables

### 3. Docker Compose
- Multi-container orchestration
- Service dependencies
- Environment variables
- Volume management
- Networking
- Multi-environment support
- Resource limits

### 4. Docker Networking
- Network types (bridge, host, overlay, none)
- Port mapping
- Service discovery
- Network isolation
- Network aliases

### 5. Docker Volumes
- Named volumes
- Bind mounts
- tmpfs mounts
- Volume sharing
- Backup and restore
- Volume drivers

### 6. Docker Security
- Running as non-root user
- Specific image versions
- Vulnerability scanning
- Secrets management
- Resource limits
- Read-only filesystem
- Network security

## Key Concepts

### Image vs Container
- **Image**: Read-only template (like a class)
- **Container**: Running instance (like an object)

### Layers
- Each Dockerfile instruction creates a layer
- Layers are cached and shared
- Order matters for caching efficiency

### Networking
- **Bridge**: Default, isolated network
- **Host**: Uses host network directly
- **Overlay**: Multi-host networking (Swarm)
- **None**: No networking

### Volumes
- **Named volumes**: Docker-managed, persistent
- **Bind mounts**: Host directory mounting
- **tmpfs**: In-memory storage (Linux only)

## Best Practices

1. **Dockerfile**:
   - Order instructions for caching
   - Minimize layers
   - Use .dockerignore
   - Run as non-root user
   - Add health checks

2. **Security**:
   - Use specific image versions
   - Scan for vulnerabilities
   - Never hardcode secrets
   - Set resource limits
   - Use read-only filesystem

3. **Networking**:
   - Use bridge networks
   - Use service names, not IPs
   - Explicit port mapping
   - Network isolation

4. **Volumes**:
   - Use named volumes for data
   - Use bind mounts for development
   - Use read-only mounts when possible
   - Backup volumes regularly

## Common Commands

```bash
# Build image
docker build -t myapp:1.0.0 .

# Run container
docker run -p 8080:8080 myapp:1.0.0

# List containers
docker ps

# View logs
docker logs <container-id>

# Execute command
docker exec -it <container-id> /bin/bash

# Docker Compose
docker-compose up
docker-compose down
```

## Related Topics

- Docker Advanced Topics
- Kubernetes Basics
- CI/CD Integration
- Security Best Practices

