package com.intellect.containerization.kubernetes;

/**
 * KUBERNETES CONFIGMAPS
 * 
 * Memory Aid: "Configuration Store" - Centralized configuration management
 * 
 * Key Concepts:
 * 1. ConfigMap - Store non-sensitive configuration
 * 2. Environment Variables - Inject as env vars
 * 3. Volume Mounts - Mount as files
 * 4. Hot Reload - Update without pod restart (with volume mounts)
 * 
 * Benefits:
 * - Separate config from code
 * - Environment-specific configs
 * - Easy updates
 * - Version control
 */
public class KubernetesConfigMaps {
    
    /**
     * ✅ GOOD: Create ConfigMap from Literal
     */
    static class LiteralConfigMapExample {
        
        public void literalConfigMap() {
            // ✅ GOOD: Create from literals
            // kubectl create configmap myapp-config \
            //   --from-literal=database.host=db-service \
            //   --from-literal=database.port=3306 \
            //   --from-literal=app.env=production
        }
    }
    
    /**
     * ✅ GOOD: Create ConfigMap from File
     */
    static class FileConfigMapExample {
        
        public void fileConfigMap() {
            // ✅ GOOD: Create from file
            // kubectl create configmap myapp-config --from-file=application.properties
            
            // ✅ GOOD: Create from directory
            // kubectl create configmap myapp-config --from-file=config/
            
            // ✅ GOOD: YAML definition
            /*
            apiVersion: v1
            kind: ConfigMap
            metadata:
              name: myapp-config
            data:
              application.properties: |
                database.host=db-service
                database.port=3306
                app.env=production
            */
        }
    }
    
    /**
     * ✅ GOOD: Use ConfigMap as Environment Variables
     */
    static class EnvVarConfigMapExample {
        
        public void envVarConfigMap() {
            // ✅ GOOD: All keys as env vars
            /*
            apiVersion: v1
            kind: Pod
            spec:
              containers:
              - name: myapp
                image: myapp:1.0.0
                envFrom:
                - configMapRef:
                    name: myapp-config
            */
            
            // ✅ GOOD: Specific keys
            /*
            apiVersion: v1
            kind: Pod
            spec:
              containers:
              - name: myapp
                image: myapp:1.0.0
                env:
                - name: DB_HOST
                  valueFrom:
                    configMapKeyRef:
                      name: myapp-config
                      key: database.host
            */
        }
    }
    
    /**
     * ✅ GOOD: Mount ConfigMap as Volume
     */
    static class VolumeMountConfigMapExample {
        
        public void volumeMountConfigMap() {
            // ✅ GOOD: Mount as volume
            /*
            apiVersion: v1
            kind: Pod
            spec:
              containers:
              - name: myapp
                image: myapp:1.0.0
                volumeMounts:
                - name: config-volume
                  mountPath: /app/config
              volumes:
              - name: config-volume
                configMap:
                  name: myapp-config
            */
            
            // ✅ Benefits:
            // - Files available in container
            // - Hot reload (with proper setup)
            // - Multiple files
        }
    }
    
    /**
     * ✅ GOOD: ConfigMap in Deployment
     */
    static class DeploymentConfigMapExample {
        
        public void deploymentConfigMap() {
            // ✅ GOOD: ConfigMap in deployment
            /*
            apiVersion: apps/v1
            kind: Deployment
            metadata:
              name: myapp-deployment
            spec:
              replicas: 3
              template:
                spec:
                  containers:
                  - name: myapp
                    image: myapp:1.0.0
                    envFrom:
                    - configMapRef:
                        name: myapp-config
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Storing Secrets in ConfigMap
     */
    static class SecretsInConfigMapAntiPattern {
        
        public void secretsInConfigMap() {
            // ❌ BAD: Secrets in ConfigMap
            /*
            apiVersion: v1
            kind: ConfigMap
            data:
              db.password: mysecretpassword  # ❌ Not encrypted
            */
            
            // ❌ PROBLEM:
            // - Not encrypted
            // - Visible in YAML
            // - Security risk
            
            // ✅ GOOD: Use Secrets
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kubernetes ConfigMaps ===\n");
        System.out.println("1. Create from literals");
        System.out.println("2. Create from files");
        System.out.println("3. Use as environment variables");
        System.out.println("4. Mount as volume");
        System.out.println("5. Use in deployments");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * CONFIGMAP:
 * - Store non-sensitive config
 * - Key-value pairs
 * - Can be files or literals
 * 
 * USAGE:
 * - Environment variables
 * - Volume mounts
 * - Command-line arguments
 * 
 * BEST PRACTICES:
 * 1. Don't store secrets
 * 2. Use for configuration
 * 3. Version control ConfigMaps
 * 4. Use volume mounts for files
 */

