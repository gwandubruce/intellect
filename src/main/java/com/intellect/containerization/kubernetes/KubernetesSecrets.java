package com.intellect.containerization.kubernetes;

/**
 * KUBERNETES SECRETS
 * 
 * Memory Aid: "Vault" - Secure storage for sensitive data
 * 
 * Key Concepts:
 * 1. Secret - Store sensitive data (base64 encoded)
 * 2. Types - Opaque, docker-registry, tls, etc.
 * 3. Environment Variables - Inject as env vars
 * 4. Volume Mounts - Mount as files
 * 5. Encryption - Encrypt at rest (with proper setup)
 * 
 * Benefits:
 * - Secure storage
 * - Separate from code
 * - Easy rotation
 * - Access control
 */
public class KubernetesSecrets {
    
    /**
     * ✅ GOOD: Create Secret from Literal
     */
    static class LiteralSecretExample {
        
        public void literalSecret() {
            // ✅ GOOD: Create from literals
            // kubectl create secret generic myapp-secret \
            //   --from-literal=db-password=secretpassword \
            //   --from-literal=api-key=secretkey123
        }
    }
    
    /**
     * ✅ GOOD: Create Secret from File
     */
    static class FileSecretExample {
        
        public void fileSecret() {
            // ✅ GOOD: Create from file
            // kubectl create secret generic myapp-secret --from-file=db-password=password.txt
            
            // ✅ GOOD: YAML definition (base64 encoded)
            /*
            apiVersion: v1
            kind: Secret
            metadata:
              name: myapp-secret
            type: Opaque
            data:
              db-password: c2VjcmV0cGFzc3dvcmQ=  # base64 encoded
              api-key: c2VjcmV0a2V5MTIz
            */
        }
    }
    
    /**
     * ✅ GOOD: Use Secret as Environment Variables
     */
    static class EnvVarSecretExample {
        
        public void envVarSecret() {
            // ✅ GOOD: All keys as env vars
            /*
            apiVersion: v1
            kind: Pod
            spec:
              containers:
              - name: myapp
                image: myapp:1.0.0
                envFrom:
                - secretRef:
                    name: myapp-secret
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
                - name: DB_PASSWORD
                  valueFrom:
                    secretKeyRef:
                      name: myapp-secret
                      key: db-password
            */
        }
    }
    
    /**
     * ✅ GOOD: Mount Secret as Volume
     */
    static class VolumeMountSecretExample {
        
        public void volumeMountSecret() {
            // ✅ GOOD: Mount as volume
            /*
            apiVersion: v1
            kind: Pod
            spec:
              containers:
              - name: myapp
                image: myapp:1.0.0
                volumeMounts:
                - name: secret-volume
                  mountPath: /app/secrets
                  readOnly: true
              volumes:
              - name: secret-volume
                secret:
                  secretName: myapp-secret
            */
        }
    }
    
    /**
     * ✅ GOOD: Docker Registry Secret
     */
    static class DockerRegistrySecretExample {
        
        public void dockerRegistrySecret() {
            // ✅ GOOD: Create registry secret
            // kubectl create secret docker-registry regcred \
            //   --docker-server=docker.io \
            //   --docker-username=username \
            //   --docker-password=password
            
            // ✅ GOOD: Use in pod
            /*
            apiVersion: v1
            kind: Pod
            spec:
              imagePullSecrets:
              - name: regcred
              containers:
              - name: myapp
                image: private-registry.io/myapp:1.0.0
            */
        }
    }
    
    /**
     * ✅ GOOD: TLS Secret
     */
    static class TLSSecretExample {
        
        public void tlsSecret() {
            // ✅ GOOD: Create TLS secret
            // kubectl create secret tls myapp-tls \
            //   --cert=tls.crt \
            //   --key=tls.key
            
            // ✅ GOOD: Use in Ingress
            /*
            apiVersion: networking.k8s.io/v1
            kind: Ingress
            spec:
              tls:
              - hosts:
                - myapp.example.com
                secretName: myapp-tls
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Base64 is Not Encryption
     */
    static class Base64NotEncryptionAntiPattern {
        
        public void base64NotEncryption() {
            // ❌ BAD: Thinking base64 is encryption
            // # Base64 is encoding, not encryption
            // # Can be easily decoded
            
            // ❌ PROBLEM:
            // - Not secure
            // - Can be decoded
            // - Visible in YAML
            
            // ✅ GOOD: Use encryption at rest
            // - Enable encryption at rest in etcd
            // - Use external secret management
            // - Rotate secrets regularly
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Committing Secrets to Git
     */
    static class CommittingSecretsAntiPattern {
        
        public void committingSecrets() {
            // ❌ BAD: Secrets in Git
            // # Committing Secret YAML to repository
            
            // ❌ PROBLEM:
            // - Secrets in version control
            // - Security breach
            // - Can't rotate easily
            
            // ✅ GOOD: Use external secret management
            // - HashiCorp Vault
            // - AWS Secrets Manager
            // - Azure Key Vault
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kubernetes Secrets ===\n");
        System.out.println("1. Create from literals");
        System.out.println("2. Create from files");
        System.out.println("3. Use as environment variables");
        System.out.println("4. Mount as volume");
        System.out.println("5. Docker registry secret");
        System.out.println("6. TLS secret");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SECRET TYPES:
 * - Opaque: Generic secret
 * - docker-registry: Registry credentials
 * - tls: TLS certificates
 * 
 * SECURITY:
 * - Base64 encoded (not encrypted)
 * - Enable encryption at rest
 * - Use external secret management
 * - Rotate regularly
 * 
 * BEST PRACTICES:
 * 1. Don't commit to Git
 * 2. Use external secret management
 * 3. Enable encryption at rest
 * 4. Rotate secrets regularly
 * 5. Use least privilege access
 */

