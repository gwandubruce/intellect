package com.intellect.database.jpa.advanced;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/**
 * JPA ADVANCED FEATURES
 * 
 * Demonstrates advanced JPA and Spring Data JPA features
 */
public class JPAAdvancedFeatures {
    
    /**
     * Entity with advanced mappings
     */
    @Entity
    @Table(name = "users")
    @NamedQueries({
        @NamedQuery(
            name = "User.findByEmail",
            query = "SELECT u FROM User u WHERE u.email = :email"
        ),
        @NamedQuery(
            name = "User.findActiveUsers",
            query = "SELECT u FROM User u WHERE u.active = true"
        )
    })
    static class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        
        @Column(nullable = false, unique = true, length = 100)
        private String email;
        
        @Column(name = "full_name", nullable = false)
        private String name;
        
        @Enumerated(EnumType.STRING)
        private UserStatus status;
        
        @Version  // Optimistic locking
        private Long version;
        
        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
        private List<Order> orders;
        
        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "department_id")
        private Department department;
        
        @ElementCollection
        @CollectionTable(name = "user_tags", joinColumns = @JoinColumn(name = "user_id"))
        @Column(name = "tag")
        private List<String> tags;
        
        @Embedded
        private Address address;
        
        // Getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public UserStatus getStatus() { return status; }
        public void setStatus(UserStatus status) { this.status = status; }
        public Long getVersion() { return version; }
        public void setVersion(Long version) { this.version = version; }
        public List<Order> getOrders() { return orders; }
        public void setOrders(List<Order> orders) { this.orders = orders; }
        public Department getDepartment() { return department; }
        public void setDepartment(Department department) { this.department = department; }
        public List<String> getTags() { return tags; }
        public void setTags(List<String> tags) { this.tags = tags; }
        public Address getAddress() { return address; }
        public void setAddress(Address address) { this.address = address; }
    }
    
    /**
     * Embedded value object
     */
    @Embeddable
    static class Address {
        private String street;
        private String city;
        private String zipCode;
        
        // Getters and setters
        public String getStreet() { return street; }
        public void setStreet(String street) { this.street = street; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getZipCode() { return zipCode; }
        public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    }
    
    enum UserStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }
    
    @Entity
    static class Order {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        
        @ManyToOne
        @JoinColumn(name = "user_id")
        private User user;
        
        // Getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public User getUser() { return user; }
        public void setUser(User user) { this.user = user; }
    }
    
    @Entity
    static class Department {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        
        // Getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
    
    /**
     * Advanced Repository with custom queries
     */
    interface UserRepository extends JpaRepository<User, Long> {
        
        // Named query
        User findByEmail(String email);
        
        // Custom JPQL query
        @Query("SELECT u FROM User u WHERE u.status = :status")
        List<User> findByStatus(@Param("status") UserStatus status);
        
        // Native query
        @Query(value = "SELECT * FROM users WHERE email LIKE %:domain%", nativeQuery = true)
        List<User> findByEmailDomain(@Param("domain") String domain);
        
        // Projection query
        @Query("SELECT u.email, u.name FROM User u WHERE u.id = :id")
        Optional<UserProjection> findUserProjectionById(@Param("id") Long id);
        
        // Update query
        @Modifying
        @Query("UPDATE User u SET u.status = :status WHERE u.id = :id")
        int updateUserStatus(@Param("id") Long id, @Param("status") UserStatus status);
        
        // Delete query
        @Modifying
        @Query("DELETE FROM User u WHERE u.status = :status")
        int deleteByStatus(@Param("status") UserStatus status);
        
        // Query with pagination
        @Query("SELECT u FROM User u WHERE u.status = :status")
        org.springframework.data.domain.Page<User> findByStatus(
            @Param("status") UserStatus status,
            org.springframework.data.domain.Pageable pageable
        );
        
        // Query with sorting
        @Query("SELECT u FROM User u")
        List<User> findAllSorted(org.springframework.data.domain.Sort sort);
        
        // Locking - Pessimistic lock
        @Lock(LockModeType.PESSIMISTIC_WRITE)
        @Query("SELECT u FROM User u WHERE u.id = :id")
        Optional<User> findByIdWithLock(@Param("id") Long id);
        
        // Query hints
        @QueryHints(@QueryHint(name = "org.hibernate.fetchSize", value = "50"))
        @Query("SELECT u FROM User u")
        List<User> findAllWithHints();
        
        // Specification (for dynamic queries)
        // Use JpaSpecificationExecutor<User> interface
    }
    
    /**
     * Projection interface
     */
    interface UserProjection {
        String getEmail();
        String getName();
    }
    
    /**
     * Custom repository implementation
     */
    static class UserRepositoryImpl implements UserRepositoryCustom {
        
        @jakarta.persistence.PersistenceContext
        private jakarta.persistence.EntityManager entityManager;
        
        @Override
        public List<User> findUsersWithComplexCriteria(String name, UserStatus status) {
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<User> query = cb.createQuery(User.class);
            Root<User> root = query.from(User.class);
            
            List<Predicate> predicates = new java.util.ArrayList<>();
            
            if (name != null) {
                predicates.add(cb.like(root.get("name"), "%" + name + "%"));
            }
            
            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            
            query.where(predicates.toArray(new Predicate[0]));
            
            return entityManager.createQuery(query).getResultList();
        }
    }
    
    interface UserRepositoryCustom {
        List<User> findUsersWithComplexCriteria(String name, UserStatus status);
    }
}

/**
 * KEY JPA FEATURES:
 * 
 * 1. NAMED QUERIES:
 *    - Define queries in entity
 *    - Compiled at startup
 *    - Type-safe
 * 
 * 2. CUSTOM QUERIES:
 *    - @Query with JPQL
 *    - @Query with native SQL
 *    - @Modifying for updates/deletes
 * 
 * 3. FETCH STRATEGIES:
 *    - EAGER: Load immediately
 *    - LAZY: Load on access
 * 
 * 4. CASCADE OPERATIONS:
 *    - ALL, PERSIST, MERGE, REMOVE, REFRESH, DETACH
 * 
 * 5. LOCKING:
 *    - Optimistic: @Version
 *    - Pessimistic: @Lock
 * 
 * 6. PROJECTIONS:
 *    - Interface projections
 *    - DTO projections
 *    - Dynamic projections
 * 
 * 7. SPECIFICATIONS:
 *    - Dynamic query building
 *    - Reusable predicates
 * 
 * 8. PAGINATION:
 *    - Pageable interface
 *    - Slice for large datasets
 * 
 * BEST PRACTICES:
 * 
 * 1. Use LAZY fetching by default
 * 2. Use @Query for complex queries
 * 3. Use projections for read-only operations
 * 4. Use pagination for large datasets
 * 5. Use optimistic locking for concurrency
 * 6. Avoid N+1 query problem
 * 7. Use batch fetching
 * 8. Monitor query performance
 */

