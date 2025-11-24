package com.intellect.systemdesign.patterns;

import java.util.*;

/**
 * CACHING PATTERN
 * 
 * Memory Aid: "Quick Access Drawer" - Store frequently used items nearby
 * 
 * Pattern: Store frequently accessed data in fast storage to improve performance
 * 
 * Cache Strategies:
 * 1. Cache-Aside (Lazy Loading) - Application loads data into cache
 * 2. Write-Through - Write to cache and database simultaneously
 * 3. Write-Behind (Write-Back) - Write to cache, async write to database
 * 4. Read-Through - Cache automatically loads from database
 */
public class CachingPattern {
    
    /**
     * ✅ GOOD: Cache-Aside Pattern (Most Common)
     */
    static class GoodCacheAsidePattern {
        
        public class ProductService {
            private final ProductRepository repository;
            private final Cache cache;
            
            public Product getProduct(Long id) {
                // ✅ GOOD: Check cache first
                Product product = cache.get("product:" + id);
                if (product != null) {
                    return product;  // Cache hit
                }
                
                // ✅ GOOD: Load from database if not in cache
                product = repository.findById(id);
                if (product != null) {
                    cache.put("product:" + id, product, 3600);  // Cache for 1 hour
                }
                
                return product;
            }
            
            public void updateProduct(Product product) {
                // ✅ GOOD: Update database
                repository.save(product);
                
                // ✅ GOOD: Invalidate cache
                cache.delete("product:" + product.getId());
            }
        }
        
        // ✅ BENEFITS:
        // - Simple to implement
        // - Cache only what's accessed
        // - Handles cache failures gracefully
    }
    
    /**
     * ✅ GOOD: Write-Through Pattern
     */
    static class GoodWriteThroughPattern {
        
        public class ProductService {
            private final ProductRepository repository;
            private final Cache cache;
            
            public void updateProduct(Product product) {
                // ✅ GOOD: Write to cache and database
                cache.put("product:" + product.getId(), product);
                repository.save(product);  // Write to database
                
                // ✅ BENEFIT: Cache always consistent with database
            }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Cache Invalidation
     */
    static class NoCacheInvalidationAntiPattern {
        
        public class ProductService {
            private final Cache cache;
            
            public void updateProduct(Product product) {
                repository.save(product);
                // ❌ BAD: Not invalidating cache
                // ❌ PROBLEM: Cache has stale data
                // Users see old data until cache expires
            }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Cache Stampede
     */
    static class CacheStampedeAntiPattern {
        
        public class ProductService {
            public Product getProduct(Long id) {
                Product product = cache.get("product:" + id);
                if (product == null) {
                    // ❌ BAD: Multiple requests might hit database simultaneously
                    product = repository.findById(id);  // Expensive query
                    cache.put("product:" + id, product);
                }
                return product;
                
                // ❌ PROBLEM: If cache expires, many requests hit database at once
            }
        }
        
        // ✅ GOOD: Use lock or probabilistic early expiration
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Caching Everything
     */
    static class CachingEverythingAntiPattern {
        
        public class ProductService {
            public Product getProduct(Long id) {
                // ❌ BAD: Caching even rarely accessed data
                Product product = cache.get("product:" + id);
                if (product == null) {
                    product = repository.findById(id);
                    cache.put("product:" + id, product);  // ❌ Caching everything
                }
                return product;
            }
            
            // ❌ PROBLEM:
            // - Memory waste
            // - Cache pollution
            // - Evicts useful data
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Wrong Cache Key
     */
    static class WrongCacheKeyAntiPattern {
        
        public class ProductService {
            public List<Product> searchProducts(String query) {
                // ❌ BAD: Using query as cache key (might be too many variations)
                String cacheKey = "search:" + query;
                List<Product> products = cache.get(cacheKey);
                
                // ❌ PROBLEM:
                // - Too many cache keys
                // - Low hit rate
                // - Memory waste
            }
        }
        
        // ✅ GOOD: Normalize query, use hash, or cache popular searches only
    }
    
    // Helper classes
    static class Product {
        Long getId() { return null; }
    }
    static class ProductRepository {
        Product findById(Long id) { return null; }
        void save(Product p) {}
    }
    static class Cache {
        <T> T get(String key) { return null; }
        void put(String key, Object value, int ttl) {}
        void put(String key, Object value) {}
        void delete(String key) {}
    }
    static Cache cache;
    static ProductRepository repository;
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Cache frequently accessed data
 * 2. Invalidate cache on updates
 * 3. Use appropriate TTL (Time To Live)
 * 4. Handle cache misses gracefully
 * 5. Consider cache eviction policies (LRU, LFU, etc.)
 * 
 * WHEN TO USE:
 * - Repeated database queries
 * - Expensive computations
 * - Read-heavy workloads
 * - Data that doesn't change often
 * 
 * WHEN NOT TO USE:
 * - Write-heavy workloads
 * - Data changes frequently
 * - Real-time data requirements
 * - Small datasets
 * 
 * COMMON MISTAKES:
 * 1. Not invalidating cache
 * 2. Cache stampede
 * 3. Caching everything
 * 4. Wrong cache key strategy
 * 5. No cache size limits
 * 6. Ignoring cache hit ratio
 */

