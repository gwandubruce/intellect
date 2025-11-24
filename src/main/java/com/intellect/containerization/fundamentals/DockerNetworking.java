package com.intellect.containerization.fundamentals;

/**
 * DOCKER NETWORKING
 * 
 * Memory Aid: "Postal System" - Containers need addresses to communicate
 * 
 * Key Concepts:
 * 1. Network Types - Bridge, host, overlay, none
 * 2. Port Mapping - Expose container ports to host
 * 3. Service Discovery - Containers find each other by name
 * 4. Network Isolation - Containers in different networks can't communicate
 * 
 * Benefits:
 * - Isolated communication
 * - Service discovery
 * - Port management
 * - Network segmentation
 */
public class DockerNetworking {
    
    /**
     * ✅ GOOD: Network Types
     */
    static class NetworkTypesExample {
        
        public void networkTypes() {
            // ✅ BRIDGE NETWORK (default):
            // - Default network for containers
            // - Containers can communicate via IP or name
            // - Isolated from host network
            // docker network create my-network
            // docker run --network my-network myapp
            
            // ✅ HOST NETWORK:
            // - Container uses host's network directly
            // - No network isolation
            // - Better performance
            // docker run --network host myapp
            
            // ✅ OVERLAY NETWORK:
            // - For Docker Swarm
            // - Multi-host networking
            // - Service discovery across hosts
            // docker network create --driver overlay my-overlay
            
            // ✅ NONE NETWORK:
            // - No networking
            // - Complete isolation
            // docker run --network none myapp
        }
    }
    
    /**
     * ✅ GOOD: Port Mapping
     * 
     * Expose container ports to host
     */
    static class PortMappingExample {
        
        public void portMapping() {
            // ✅ GOOD: Port mapping
            // docker run -p 8080:8080 myapp
            // Format: -p host_port:container_port
            
            // ✅ GOOD: Multiple ports
            // docker run -p 8080:8080 -p 8443:8443 myapp
            
            // ✅ GOOD: Bind to specific interface
            // docker run -p 127.0.0.1:8080:8080 myapp  # Only localhost
            
            // ✅ GOOD: Random host port
            // docker run -p 8080 myapp  # Docker assigns host port
            
            // ✅ GOOD: Port ranges
            // docker run -p 8000-8010:8000-8010 myapp
        }
    }
    
    /**
     * ✅ GOOD: Service Discovery
     * 
     * Containers find each other by name
     */
    static class ServiceDiscoveryExample {
        
        public void serviceDiscovery() {
            // ✅ GOOD: Custom network with service discovery
            // docker network create app-network
            // docker run --name db --network app-network mysql:8.0
            // docker run --name app --network app-network myapp
            
            // ✅ In app container, connect to db using:
            // - Hostname: "db" (service name)
            // - Port: 3306 (container port)
            // Connection string: jdbc:mysql://db:3306/mydb
            
            // ✅ Benefits:
            // - No hardcoded IPs
            // - Automatic DNS resolution
            // - Works with container restarts
        }
    }
    
    /**
     * ✅ GOOD: Network Isolation
     * 
     * Separate networks for security
     */
    static class NetworkIsolationExample {
        
        public void networkIsolation() {
            // ✅ GOOD: Separate networks
            /*
            # Frontend network
            docker network create frontend-network
            docker run --name nginx --network frontend-network nginx
            docker run --name app --network frontend-network myapp
            
            # Backend network
            docker network create backend-network
            docker run --name db --network backend-network mysql:8.0
            
            # App connects to both
            docker network connect backend-network app
            */
            
            // ✅ Benefits:
            // - Security isolation
            // - Network segmentation
            // - Controlled access
        }
    }
    
    /**
     * ✅ GOOD: Docker Compose Networking
     */
    static class ComposeNetworkingExample {
        
        public void composeNetworking() {
            // ✅ GOOD: docker-compose.yml
            /*
            services:
              app:
                networks:
                  - frontend
                  - backend
              
              db:
                networks:
                  - backend
              
              nginx:
                networks:
                  - frontend
            
            networks:
              frontend:
                driver: bridge
              backend:
                driver: bridge
            */
            
            // ✅ Service discovery:
            // - app can reach db via "db" hostname
            // - nginx can reach app via "app" hostname
            // - db and nginx can't reach each other
        }
    }
    
    /**
     * ✅ GOOD: Network Aliases
     * 
     * Multiple names for same container
     */
    static class NetworkAliasesExample {
        
        public void networkAliases() {
            // ✅ GOOD: Network aliases
            // docker run --name app --network my-network \
            //   --network-alias api \
            //   --network-alias backend \
            //   myapp
            
            // ✅ Container can be reached via:
            // - app (container name)
            // - api (alias)
            // - backend (alias)
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Using Host Network in Production
     */
    static class HostNetworkAntiPattern {
        
        public void hostNetworkInProduction() {
            // ❌ BAD: Host network in production
            // docker run --network host myapp
            
            // ❌ PROBLEM:
            // - No network isolation
            // - Port conflicts
            // - Security risk
            // - Can't use same port on multiple containers
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Hardcoded IP Addresses
     */
    static class HardcodedIPAntiPattern {
        
        public void hardcodedIPs() {
            // ❌ BAD: Hardcoded IPs
            // Connection string: jdbc:mysql://172.17.0.2:3306/mydb
            
            // ❌ PROBLEM:
            // - IPs change on restart
            // - Not portable
            // - Breaks with network changes
            
            // ✅ GOOD: Use service names
            // Connection string: jdbc:mysql://db:3306/mydb
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Exposing All Ports
     */
    static class ExposingAllPortsAntiPattern {
        
        public void exposingAllPorts() {
            // ❌ BAD: Exposing all ports
            // docker run -P myapp  # Exposes all EXPOSE ports
            
            // ❌ PROBLEM:
            // - Security risk
            // - Port conflicts
            // - Unnecessary exposure
            
            // ✅ GOOD: Explicit port mapping
            // docker run -p 8080:8080 myapp
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Networking ===\n");
        System.out.println("1. Network types (bridge, host, overlay, none)");
        System.out.println("2. Port mapping");
        System.out.println("3. Service discovery");
        System.out.println("4. Network isolation");
        System.out.println("5. Network aliases");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * NETWORK TYPES:
 * - Bridge: Default, isolated
 * - Host: Uses host network
 * - Overlay: Multi-host (Swarm)
 * - None: No networking
 * 
 * PORT MAPPING:
 * - Format: host_port:container_port
 * - Expose container ports to host
 * - Can bind to specific interface
 * 
 * SERVICE DISCOVERY:
 * - Containers find each other by name
 * - Automatic DNS resolution
 * - Works across networks
 * 
 * NETWORK ISOLATION:
 * - Separate networks = isolation
 * - Security segmentation
 * - Controlled access
 * 
 * BEST PRACTICES:
 * 1. Use bridge networks
 * 2. Use service names, not IPs
 * 3. Explicit port mapping
 * 4. Network isolation for security
 * 5. Use network aliases for flexibility
 */

