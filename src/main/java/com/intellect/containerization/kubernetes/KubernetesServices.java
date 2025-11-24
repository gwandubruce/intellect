package com.intellect.containerization.kubernetes;

/**
 * KUBERNETES SERVICES
 * 
 * Memory Aid: "Service Directory" - Provides stable endpoint to find pods
 * 
 * Key Concepts:
 * 1. ClusterIP - Internal service (default)
 * 2. NodePort - Expose on node port
 * 3. LoadBalancer - Cloud load balancer
 * 4. ExternalName - External service alias
 * 5. Service Discovery - DNS-based discovery
 * 
 * Benefits:
 * - Stable network endpoint
 * - Load balancing
 * - Service discovery
 * - Abstraction from pods
 */
public class KubernetesServices {
    
    /**
     * ✅ GOOD: ClusterIP Service
     * 
     * Internal service (default)
     */
    static class ClusterIPServiceExample {
        
        public void clusterIPService() {
            // ✅ GOOD: ClusterIP service
            /*
            apiVersion: v1
            kind: Service
            metadata:
              name: myapp-service
            spec:
              type: ClusterIP
              selector:
                app: myapp
              ports:
              - port: 80
                targetPort: 8080
                protocol: TCP
            */
            
            // ✅ Characteristics:
            // - Internal only
            // - Accessible within cluster
            // - DNS name: myapp-service.namespace.svc.cluster.local
            // - Short name: myapp-service
        }
    }
    
    /**
     * ✅ GOOD: NodePort Service
     * 
     * Expose on node port
     */
    static class NodePortServiceExample {
        
        public void nodePortService() {
            // ✅ GOOD: NodePort service
            /*
            apiVersion: v1
            kind: Service
            metadata:
              name: myapp-service
            spec:
              type: NodePort
              selector:
                app: myapp
              ports:
              - port: 80
                targetPort: 8080
                nodePort: 30080
                protocol: TCP
            */
            
            // ✅ Access:
            // - <node-ip>:30080
            // - Any node in cluster
            // - Port range: 30000-32767
        }
    }
    
    /**
     * ✅ GOOD: LoadBalancer Service
     * 
     * Cloud load balancer
     */
    static class LoadBalancerServiceExample {
        
        public void loadBalancerService() {
            // ✅ GOOD: LoadBalancer service
            /*
            apiVersion: v1
            kind: Service
            metadata:
              name: myapp-service
            spec:
              type: LoadBalancer
              selector:
                app: myapp
              ports:
              - port: 80
                targetPort: 8080
            */
            
            // ✅ Characteristics:
            // - Cloud provider creates load balancer
            // - External IP assigned
            // - Routes to nodes
            // - Cloud-specific annotations
        }
    }
    
    /**
     * ✅ GOOD: Service Discovery
     * 
     * DNS-based service discovery
     */
    static class ServiceDiscoveryExample {
        
        public void serviceDiscovery() {
            // ✅ GOOD: Service discovery via DNS
            // Full DNS: myapp-service.default.svc.cluster.local
            // Short name: myapp-service
            // Namespace: myapp-service.namespace
            
            // ✅ In application:
            // Connection string: jdbc:mysql://db-service:3306/mydb
            // HTTP client: http://api-service:8080/api
            
            // ✅ Benefits:
            // - No hardcoded IPs
            // - Automatic DNS resolution
            // - Works with pod restarts
        }
    }
    
    /**
     * ✅ GOOD: Headless Service
     * 
     * Service without cluster IP
     */
    static class HeadlessServiceExample {
        
        public void headlessService() {
            // ✅ GOOD: Headless service
            /*
            apiVersion: v1
            kind: Service
            metadata:
              name: myapp-service
            spec:
              clusterIP: None
              selector:
                app: myapp
              ports:
              - port: 8080
            */
            
            // ✅ Use cases:
            // - StatefulSets
            // - Direct pod access
            // - Service mesh
            // - Custom load balancing
        }
    }
    
    /**
     * ✅ GOOD: ExternalName Service
     * 
     * External service alias
     */
    static class ExternalNameServiceExample {
        
        public void externalNameService() {
            // ✅ GOOD: ExternalName service
            /*
            apiVersion: v1
            kind: Service
            metadata:
              name: external-db
            spec:
              type: ExternalName
              externalName: database.example.com
              ports:
              - port: 3306
            */
            
            // ✅ Use cases:
            // - External databases
            // - External APIs
            // - Migration scenarios
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Using NodePort in Production
     */
    static class NodePortInProductionAntiPattern {
        
        public void nodePortInProduction() {
            // ❌ BAD: NodePort for production
            /*
            spec:
              type: NodePort
            */
            
            // ❌ PROBLEM:
            // - Exposes node IPs
            // - No load balancing
            // - Port management
            // - Security risk
            
            // ✅ GOOD: Use LoadBalancer or Ingress
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Wrong Selector
     */
    static class WrongSelectorAntiPattern {
        
        public void wrongSelector() {
            // ❌ BAD: Selector doesn't match pods
            /*
            spec:
              selector:
                app: myapp
                version: v1  # Pods have version: v2
            */
            
            // ❌ PROBLEM:
            // - No endpoints
            // - Service doesn't route to pods
            // - Connection failures
            
            // ✅ GOOD: Match pod labels
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kubernetes Services ===\n");
        System.out.println("1. ClusterIP - Internal service");
        System.out.println("2. NodePort - Expose on node port");
        System.out.println("3. LoadBalancer - Cloud load balancer");
        System.out.println("4. Service discovery - DNS-based");
        System.out.println("5. Headless service - No cluster IP");
        System.out.println("6. ExternalName - External service alias");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SERVICE TYPES:
 * - ClusterIP: Internal (default)
 * - NodePort: Expose on node
 * - LoadBalancer: Cloud LB
 * - ExternalName: External alias
 * 
 * SERVICE DISCOVERY:
 * - DNS-based
 * - Format: service.namespace.svc.cluster.local
 * - Short name: service
 * 
 * SELECTOR:
 * - Matches pod labels
 * - Creates endpoints
 * - Load balances to pods
 * 
 * BEST PRACTICES:
 * 1. Use ClusterIP for internal services
 * 2. Use LoadBalancer or Ingress for external
 * 3. Match selectors to pod labels
 * 4. Use service discovery, not IPs
 * 5. Use headless for StatefulSets
 */

