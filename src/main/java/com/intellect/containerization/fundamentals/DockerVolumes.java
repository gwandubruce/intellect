package com.intellect.containerization.fundamentals;

/**
 * DOCKER VOLUMES
 * 
 * Memory Aid: "External Hard Drive" - Persistent storage outside container
 * 
 * Key Concepts:
 * 1. Named Volumes - Managed by Docker, persistent
 * 2. Bind Mounts - Mount host directory into container
 * 3. tmpfs - In-memory storage (Linux only)
 * 4. Volume Drivers - Plugins for different storage backends
 * 
 * Benefits:
 * - Data persistence
 * - Data sharing between containers
 * - Backup and restore
 * - Performance optimization
 */
public class DockerVolumes {
    
    /**
     * ✅ GOOD: Named Volumes
     * 
     * Docker-managed persistent storage
     */
    static class NamedVolumesExample {
        
        public void namedVolumes() {
            // ✅ GOOD: Create named volume
            // docker volume create my-data
            
            // ✅ GOOD: Use named volume
            // docker run -v my-data:/var/lib/mysql mysql:8.0
            
            // ✅ GOOD: Anonymous volume (auto-created)
            // docker run -v /var/lib/mysql mysql:8.0
            
            // ✅ Benefits:
            // - Managed by Docker
            // - Persistent across container restarts
            // - Can be shared between containers
            // - Easy backup/restore
        }
    }
    
    /**
     * ✅ GOOD: Bind Mounts
     * 
     * Mount host directory into container
     */
    static class BindMountsExample {
        
        public void bindMounts() {
            // ✅ GOOD: Bind mount
            // docker run -v /host/path:/container/path myapp
            
            // ✅ GOOD: Read-only bind mount
            // docker run -v /host/path:/container/path:ro myapp
            
            // ✅ Use cases:
            // - Development (source code)
            // - Configuration files
            // - Logs
            // - Read-only data
            
            // ✅ Benefits:
            // - Direct access to host files
            // - Development workflow
            // - Easy configuration
        }
    }
    
    /**
     * ✅ GOOD: tmpfs Mounts
     * 
     * In-memory storage (Linux only)
     */
    static class TmpfsMountsExample {
        
        public void tmpfsMounts() {
            // ✅ GOOD: tmpfs mount
            // docker run --tmpfs /tmp myapp
            
            // ✅ GOOD: tmpfs with options
            // docker run --tmpfs /tmp:rw,noexec,nosuid,size=100m myapp
            
            // ✅ Use cases:
            // - Temporary files
            // - Sensitive data (cleared on stop)
            // - High-performance I/O
            // - Cache directories
            
            // ✅ Benefits:
            // - Fast (in-memory)
            // - Automatic cleanup
            // - Security (no disk persistence)
        }
    }
    
    /**
     * ✅ GOOD: Volume Sharing
     * 
     * Share volumes between containers
     */
    static class VolumeSharingExample {
        
        public void volumeSharing() {
            // ✅ GOOD: Share volume between containers
            // docker run --name db -v db-data:/var/lib/mysql mysql:8.0
            // docker run --name backup --volumes-from db backup-tool
            
            // ✅ GOOD: Multiple containers, same volume
            // docker run --name app1 -v shared-data:/data myapp
            // docker run --name app2 -v shared-data:/data myapp
            
            // ✅ Benefits:
            // - Data sharing
            // - Backup containers
            // - Data migration
        }
    }
    
    /**
     * ✅ GOOD: Docker Compose Volumes
     */
    static class ComposeVolumesExample {
        
        public void composeVolumes() {
            // ✅ GOOD: docker-compose.yml
            /*
            services:
              db:
                volumes:
                  - db-data:/var/lib/mysql
                  - ./init.sql:/docker-entrypoint-initdb.d/init.sql:ro
              
              app:
                volumes:
                  - ./logs:/app/logs
                  - app-cache:/app/cache
                  - /host/path:/container/path
            
            volumes:
              db-data:
                driver: local
              app-cache:
                driver: local
            */
            
            // ✅ Volume types in compose:
            // - Named volumes: db-data
            // - Bind mounts: ./logs
            // - Absolute paths: /host/path
        }
    }
    
    /**
     * ✅ GOOD: Volume Backup and Restore
     */
    static class VolumeBackupExample {
        
        public void volumeBackup() {
            // ✅ GOOD: Backup volume
            // docker run --rm -v db-data:/data -v $(pwd):/backup \
            //   alpine tar czf /backup/backup.tar.gz /data
            
            // ✅ GOOD: Restore volume
            // docker run --rm -v db-data:/data -v $(pwd):/backup \
            //   alpine tar xzf /backup/backup.tar.gz -C /
            
            // ✅ Benefits:
            // - Data backup
            // - Migration
            // - Disaster recovery
        }
    }
    
    /**
     * ✅ GOOD: Volume Drivers
     * 
     * Use different storage backends
     */
    static class VolumeDriversExample {
        
        public void volumeDrivers() {
            // ✅ GOOD: Local driver (default)
            // docker volume create --driver local my-volume
            
            // ✅ GOOD: NFS driver
            // docker volume create --driver local \
            //   --opt type=nfs \
            //   --opt o=addr=nfs-server,ro \
            //   --opt device=:/path/to/share \
            //   nfs-volume
            
            // ✅ Other drivers:
            // - AWS EBS
            // - Azure File
            // - Google Cloud Storage
            // - Ceph
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Storing Data in Container
     */
    static class DataInContainerAntiPattern {
        
        public void dataInContainer() {
            // ❌ BAD: No volume, data in container
            // docker run myapp
            // # Data stored in container filesystem
            
            // ❌ PROBLEM:
            // - Data lost when container removed
            // - Can't share data
            // - No persistence
            
            // ✅ GOOD: Use volumes
            // docker run -v my-data:/app/data myapp
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Bind Mounting Sensitive Directories
     */
    static class BindMountSensitiveAntiPattern {
        
        public void bindMountSensitive() {
            // ❌ BAD: Bind mounting sensitive directories
            // docker run -v /etc:/container/etc myapp
            // docker run -v /root:/container/root myapp
            
            // ❌ PROBLEM:
            // - Security risk
            // - Container can modify host
            // - Privilege escalation
            
            // ✅ GOOD: Only mount what's needed
            // docker run -v /host/config:/app/config:ro myapp
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Not Using Read-Only Mounts
     */
    static class NotReadOnlyAntiPattern {
        
        public void notReadOnly() {
            // ❌ BAD: Writable mount for read-only data
            // docker run -v /host/config:/app/config myapp
            
            // ❌ PROBLEM:
            // - Container can modify host files
            // - Security risk
            // - Unintended changes
            
            // ✅ GOOD: Use read-only mount
            // docker run -v /host/config:/app/config:ro myapp
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Volumes ===\n");
        System.out.println("1. Named volumes - Docker-managed persistent storage");
        System.out.println("2. Bind mounts - Host directory mounting");
        System.out.println("3. tmpfs mounts - In-memory storage");
        System.out.println("4. Volume sharing - Between containers");
        System.out.println("5. Volume backup and restore");
        System.out.println("6. Volume drivers - Different storage backends");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * NAMED VOLUMES:
 * - Managed by Docker
 * - Persistent
 * - Can be shared
 * - Easy backup
 * 
 * BIND MOUNTS:
 * - Host directory
 * - Direct access
 * - Development workflow
 * - Can be read-only
 * 
 * tmpfs MOUNTS:
 * - In-memory
 * - Fast
 * - Auto-cleanup
 * - Linux only
 * 
 * BEST PRACTICES:
 * 1. Use named volumes for data
 * 2. Use bind mounts for development
 * 3. Use read-only mounts when possible
 * 4. Don't mount sensitive directories
 * 5. Backup volumes regularly
 */

