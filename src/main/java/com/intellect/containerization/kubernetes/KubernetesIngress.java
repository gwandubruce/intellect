package com.intellect.containerization.kubernetes;

/**
 * KUBERNETES INGRESS
 * 
 * Memory Aid: "Traffic Director" - Routes external traffic to services
 * 
 * Key Concepts:
 * 1. Ingress - HTTP/HTTPS routing rules
 * 2. Ingress Controller - Implements ingress rules
 * 3. TLS Termination - SSL/TLS at ingress
 * 4. Path-based Routing - Route by URL path
 * 5. Host-based Routing - Route by hostname
 * 
 * Benefits:
 * - Single entry point
 * - SSL/TLS termination
 * - Path-based routing
 * - Load balancing
 */
public class KubernetesIngress {
    
    /**
     * ✅ GOOD: Basic Ingress
     */
    static class BasicIngressExample {
        
        public void basicIngress() {
            // ✅ GOOD: Basic ingress
            /*
            apiVersion: networking.k8s.io/v1
            kind: Ingress
            metadata:
              name: myapp-ingress
            spec:
              rules:
              - host: myapp.example.com
                http:
                  paths:
                  - path: /
                    pathType: Prefix
                    backend:
                      service:
                        name: myapp-service
                        port:
                          number: 80
            */
        }
    }
    
    /**
     * ✅ GOOD: TLS Ingress
     */
    static class TLSIngressExample {
        
        public void tlsIngress() {
            // ✅ GOOD: TLS termination
            /*
            apiVersion: networking.k8s.io/v1
            kind: Ingress
            metadata:
              name: myapp-ingress
            spec:
              tls:
              - hosts:
                - myapp.example.com
                secretName: myapp-tls
              rules:
              - host: myapp.example.com
                http:
                  paths:
                  - path: /
                    pathType: Prefix
                    backend:
                      service:
                        name: myapp-service
                        port:
                          number: 80
            */
        }
    }
    
    /**
     * ✅ GOOD: Path-based Routing
     */
    static class PathBasedRoutingExample {
        
        public void pathBasedRouting() {
            // ✅ GOOD: Multiple paths
            /*
            apiVersion: networking.k8s.io/v1
            kind: Ingress
            metadata:
              name: myapp-ingress
            spec:
              rules:
              - host: example.com
                http:
                  paths:
                  - path: /api
                    pathType: Prefix
                    backend:
                      service:
                        name: api-service
                        port:
                          number: 80
                  - path: /web
                    pathType: Prefix
                    backend:
                      service:
                        name: web-service
                        port:
                          number: 80
            */
        }
    }
    
    /**
     * ✅ GOOD: Host-based Routing
     */
    static class HostBasedRoutingExample {
        
        public void hostBasedRouting() {
            // ✅ GOOD: Multiple hosts
            /*
            apiVersion: networking.k8s.io/v1
            kind: Ingress
            metadata:
              name: myapp-ingress
            spec:
              rules:
              - host: api.example.com
                http:
                  paths:
                  - path: /
                    pathType: Prefix
                    backend:
                      service:
                        name: api-service
                        port:
                          number: 80
              - host: web.example.com
                http:
                  paths:
                  - path: /
                    pathType: Prefix
                    backend:
                      service:
                        name: web-service
                        port:
                          number: 80
            */
        }
    }
    
    /**
     * ✅ GOOD: Ingress Annotations
     */
    static class IngressAnnotationsExample {
        
        public void ingressAnnotations() {
            // ✅ GOOD: Nginx ingress annotations
            /*
            apiVersion: networking.k8s.io/v1
            kind: Ingress
            metadata:
              name: myapp-ingress
              annotations:
                nginx.ingress.kubernetes.io/rewrite-target: /
                nginx.ingress.kubernetes.io/ssl-redirect: "true"
                nginx.ingress.kubernetes.io/rate-limit: "100"
            spec:
              rules:
              - host: myapp.example.com
                http:
                  paths:
                  - path: /
                    pathType: Prefix
                    backend:
                      service:
                        name: myapp-service
                        port:
                          number: 80
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kubernetes Ingress ===\n");
        System.out.println("1. Basic ingress");
        System.out.println("2. TLS termination");
        System.out.println("3. Path-based routing");
        System.out.println("4. Host-based routing");
        System.out.println("5. Ingress annotations");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * INGRESS:
 * - HTTP/HTTPS routing
 * - Single entry point
 * - Requires ingress controller
 * 
 * ROUTING:
 * - Path-based: Route by URL path
 * - Host-based: Route by hostname
 * 
 * TLS:
 * - SSL/TLS termination
 * - Certificate management
 * - Let's Encrypt integration
 * 
 * BEST PRACTICES:
 * 1. Use TLS for production
 * 2. Use path-based routing
 * 3. Configure rate limiting
 * 4. Use annotations for controller-specific features
 */

