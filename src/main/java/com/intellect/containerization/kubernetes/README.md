# Kubernetes Basics

## Overview

Core Kubernetes concepts and patterns for container orchestration.

## Topics Covered

### 1. Kubernetes Concepts
- Pods, Services, Deployments, ReplicaSets, Namespaces
- Resource relationships
- Labels and selectors

### 2. Deployments
- Rolling updates
- Rollback
- Health checks
- Resource limits

### 3. Services
- ClusterIP, NodePort, LoadBalancer
- Service discovery
- Headless services

### 4. ConfigMaps
- Configuration management
- Environment variables
- Volume mounts

### 5. Secrets
- Secret management
- TLS certificates
- Docker registry secrets

### 6. Ingress
- HTTP/HTTPS routing
- TLS termination
- Path and host-based routing

### 7. Scaling
- HPA (Horizontal Pod Autoscaler)
- VPA (Vertical Pod Autoscaler)
- Cluster Autoscaler

## Key Concepts

### Pod
- Smallest deployable unit
- Contains one or more containers
- Ephemeral

### Service
- Stable network endpoint
- Load balances to pods
- Service discovery

### Deployment
- Manages ReplicaSet
- Rolling updates
- Rollback capability

## Best Practices

1. Use Deployments, not Pods
2. Set resource limits
3. Add health checks
4. Use ConfigMaps for config
5. Use Secrets for sensitive data
6. Use namespaces for separation
7. Enable autoscaling

