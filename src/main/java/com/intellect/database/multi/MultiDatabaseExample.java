package com.intellect.database.multi;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

/**
 * MULTI-DATABASE CONFIGURATION
 * 
 * Demonstrates configuring multiple databases in Spring Boot
 * 
 * Use Cases:
 * - Separate read/write databases
 * - Microservices with different databases
 * - Legacy system integration
 * - Multi-tenant applications
 */
@Configuration
public class MultiDatabaseExample {
    
    /**
     * Primary DataSource (MySQL)
     */
    @Primary
    @Bean(name = "primaryDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.primary")
    public DataSource primaryDataSource() {
        return DataSourceBuilder.create().build();
    }
    
    /**
     * Secondary DataSource (PostgreSQL)
     */
    @Bean(name = "secondaryDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.secondary")
    public DataSource secondaryDataSource() {
        return DataSourceBuilder.create().build();
    }
    
    /**
     * Primary EntityManagerFactory
     */
    @Primary
    @Bean(name = "primaryEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean primaryEntityManagerFactory(
            @Qualifier("primaryDataSource") DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);
        em.setPackagesToScan("com.intellect.database.multi.primary");
        em.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        em.setJpaPropertyMap(properties);
        
        return em;
    }
    
    /**
     * Secondary EntityManagerFactory
     */
    @Bean(name = "secondaryEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean secondaryEntityManagerFactory(
            @Qualifier("secondaryDataSource") DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);
        em.setPackagesToScan("com.intellect.database.multi.secondary");
        em.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        em.setJpaPropertyMap(properties);
        
        return em;
    }
    
    /**
     * Primary TransactionManager
     */
    @Primary
    @Bean(name = "primaryTransactionManager")
    public PlatformTransactionManager primaryTransactionManager(
            @Qualifier("primaryEntityManagerFactory") LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(emf.getObject());
    }
    
    /**
     * Secondary TransactionManager
     */
    @Bean(name = "secondaryTransactionManager")
    public PlatformTransactionManager secondaryTransactionManager(
            @Qualifier("secondaryEntityManagerFactory") LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(emf.getObject());
    }
}

/**
 * PRIMARY DATABASE REPOSITORY CONFIGURATION
 */
@Configuration
@EnableJpaRepositories(
    basePackages = "com.intellect.database.multi.primary",
    entityManagerFactoryRef = "primaryEntityManagerFactory",
    transactionManagerRef = "primaryTransactionManager"
)
class PrimaryDatabaseConfig {
    // Configuration for primary database repositories
}

/**
 * SECONDARY DATABASE REPOSITORY CONFIGURATION
 */
@Configuration
@EnableJpaRepositories(
    basePackages = "com.intellect.database.multi.secondary",
    entityManagerFactoryRef = "secondaryEntityManagerFactory",
    transactionManagerRef = "secondaryTransactionManager"
)
class SecondaryDatabaseConfig {
    // Configuration for secondary database repositories
}

/**
 * SERVICE USING MULTIPLE DATABASES
 */
class MultiDatabaseService {
    
    private final com.intellect.database.multi.primary.UserRepository primaryUserRepository;
    private final com.intellect.database.multi.secondary.AnalyticsRepository secondaryAnalyticsRepository;
    
    public MultiDatabaseService(
            com.intellect.database.multi.primary.UserRepository primaryUserRepository,
            com.intellect.database.multi.secondary.AnalyticsRepository secondaryAnalyticsRepository) {
        this.primaryUserRepository = primaryUserRepository;
        this.secondaryAnalyticsRepository = secondaryAnalyticsRepository;
    }
    
    @org.springframework.transaction.annotation.Transactional(transactionManager = "primaryTransactionManager")
    public void createUser(String name, String email) {
        // Write to primary database
        // ...
    }
    
    @org.springframework.transaction.annotation.Transactional(transactionManager = "secondaryTransactionManager")
    public void logAnalytics(String event) {
        // Write to secondary database
        // ...
    }
    
    /**
     * Distributed transaction (requires JTA)
     */
    @org.springframework.transaction.annotation.Transactional
    public void distributedOperation() {
        // Requires JTA transaction manager
        // Both databases participate in same transaction
    }
}

/**
 * APPLICATION.PROPERTIES CONFIGURATION:
 * 
 * # Primary Database (MySQL)
 * spring.datasource.primary.url=jdbc:mysql://localhost:3306/primarydb
 * spring.datasource.primary.username=root
 * spring.datasource.primary.password=password
 * spring.datasource.primary.driver-class-name=com.mysql.cj.jdbc.Driver
 * 
 * # Secondary Database (PostgreSQL)
 * spring.datasource.secondary.url=jdbc:postgresql://localhost:5432/secondarydb
 * spring.datasource.secondary.username=postgres
 * spring.datasource.secondary.password=password
 * spring.datasource.secondary.driver-class-name=org.postgresql.Driver
 * 
 * KEY CONCEPTS:
 * 
 * 1. MULTIPLE DATASOURCES:
 *    - Define multiple DataSource beans
 *    - Use @Primary for default
 *    - Use @Qualifier to inject specific datasource
 * 
 * 2. MULTIPLE ENTITY MANAGERS:
 *    - One EntityManagerFactory per datasource
 *    - Separate package scanning
 *    - Different JPA properties
 * 
 * 3. MULTIPLE TRANSACTION MANAGERS:
 *    - One TransactionManager per EntityManager
 *    - Specify in @Transactional
 * 
 * 4. REPOSITORY CONFIGURATION:
 *    - Use @EnableJpaRepositories multiple times
 *    - Specify basePackages, entityManagerFactoryRef, transactionManagerRef
 * 
 * 5. DISTRIBUTED TRANSACTIONS:
 *    - Use JTA for distributed transactions
 *    - Requires JTA transaction manager (Atomikos, Bitronix)
 * 
 * BEST PRACTICES:
 * 
 * 1. Use @Primary for main database
 * 2. Separate entity packages
 * 3. Use explicit transaction managers
 * 4. Consider read/write splitting
 * 5. Monitor connection pools separately
 * 6. Use connection pool sizing per database
 * 7. Consider using routing datasource for read/write splitting
 */

