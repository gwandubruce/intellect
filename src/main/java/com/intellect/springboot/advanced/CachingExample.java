package com.intellect.springboot.advanced;

import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * SPRING CACHING - Performance Optimization
 * 
 * Demonstrates Spring Cache abstraction for caching
 * 
 * Analogy: Cache = Fast memory storage - avoid expensive operations
 * 
 * Benefits:
 * - Reduce database load
 * - Improve response time
 * - Reduce computation overhead
 */
@CacheConfig(cacheNames = "users")  // Default cache name
@Service
public class CachingExample {
    
    private final Map<Long, User> userDatabase = new HashMap<>();
    
    /**
     * @Cacheable - Cache result, skip method execution if cached
     * 
     * First call: Executes method, caches result
     * Subsequent calls: Returns cached result, skips method
     */
    @Cacheable(key = "#id")
    public User getUserById(Long id) {
        System.out.println("Fetching user from database: " + id);
        // Simulate database call
        simulateDelay();
        return userDatabase.getOrDefault(id, new User(id, "User " + id));
    }
    
    /**
     * @Cacheable with condition - Only cache if condition is true
     */
    @Cacheable(key = "#id", condition = "#id > 0")
    public User getUserWithCondition(Long id) {
        System.out.println("Fetching user: " + id);
        return userDatabase.getOrDefault(id, new User(id, "User " + id));
    }
    
    /**
     * @Cacheable with unless - Don't cache if condition is true
     */
    @Cacheable(key = "#id", unless = "#result == null")
    public User getUserUnlessNull(Long id) {
        return userDatabase.get(id);
    }
    
    /**
     * @CachePut - Always execute method and update cache
     * 
     * Use when you want to update cache after method execution
     */
    @CachePut(key = "#user.id")
    public User updateUser(User user) {
        System.out.println("Updating user: " + user.getId());
        userDatabase.put(user.getId(), user);
        return user;
    }
    
    /**
     * @CacheEvict - Remove entry from cache
     * 
     * beforeInvocation = true: Evict before method execution
     * allEntries = true: Clear entire cache
     */
    @CacheEvict(key = "#id")
    public void deleteUser(Long id) {
        System.out.println("Deleting user: " + id);
        userDatabase.remove(id);
    }
    
    /**
     * @CacheEvict with allEntries - Clear entire cache
     */
    @CacheEvict(allEntries = true)
    public void clearAllCache() {
        System.out.println("Clearing all cache");
    }
    
    /**
     * @Caching - Multiple cache operations
     */
    @Caching(
        evict = {
            @CacheEvict(value = "users", key = "#id"),
            @CacheEvict(value = "userList", allEntries = true)
        },
        put = {
            @CachePut(value = "users", key = "#result.id")
        }
    )
    public User updateAndEvict(Long id, String name) {
        User user = new User(id, name);
        userDatabase.put(id, user);
        return user;
    }
    
    /**
     * Custom key generator using SpEL
     */
    @Cacheable(key = "'user:' + #id + ':' + #type")
    public User getUserByIdAndType(Long id, String type) {
        return userDatabase.get(id);
    }
    
    private void simulateDelay() {
        try {
            Thread.sleep(100);  // Simulate database delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // User entity
    static class User {
        private Long id;
        private String name;
        
        public User(Long id, String name) {
            this.id = id;
            this.name = name;
        }
        
        public Long getId() { return id; }
        public String getName() { return name; }
    }
}

/**
 * CACHE CONFIGURATION
 * 
 * Add to your configuration class:
 * 
 * @Configuration
 * @EnableCaching
 * public class CacheConfig {
 *     
 *     @Bean
 *     public CacheManager cacheManager() {
 *         // Simple cache manager (in-memory)
 *         SimpleCacheManager cacheManager = new SimpleCacheManager();
 *         cacheManager.setCaches(Arrays.asList(
 *             new ConcurrentMapCache("users"),
 *             new ConcurrentMapCache("products")
 *         ));
 *         return cacheManager;
 *     }
 *     
 *     // Or use Redis cache manager
 *     @Bean
 *     public RedisCacheManager redisCacheManager(RedisConnectionFactory factory) {
 *         RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
 *             .entryTtl(Duration.ofMinutes(10))
 *             .serializeValuesWith(RedisSerializationContext.SerializationPair
 *                 .fromSerializer(new GenericJackson2JsonRedisSerializer()));
 *         
 *         return RedisCacheManager.builder(factory)
 *             .cacheDefaults(config)
 *             .build();
 *     }
 * }
 * 
 * KEY ANNOTATIONS:
 * 
 * @EnableCaching - Enable Spring caching
 * @Cacheable - Cache method result
 * @CachePut - Update cache
 * @CacheEvict - Remove from cache
 * @Caching - Multiple cache operations
 * @CacheConfig - Default cache configuration
 * 
 * CACHE PROVIDERS:
 * - Simple (in-memory)
 * - Caffeine (high-performance)
 * - Redis (distributed)
 * - EhCache (enterprise)
 */

