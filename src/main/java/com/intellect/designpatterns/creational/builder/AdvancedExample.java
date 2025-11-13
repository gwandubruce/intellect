package com.intellect.designpatterns.creational.builder;

import java.util.function.Consumer;

/**
 * ADVANCED EXAMPLE: Builder with Inheritance and Generic Builder
 * 
 * Advanced scenario: SQL Query Builder with inheritance
 * - Generic builder base class
 * - Specialized builders for different query types
 * - Method chaining with inheritance
 * - Builder with lambda support
 * 
 * This demonstrates advanced builder patterns
 */
public class AdvancedExample {
    
    // Base query class
    static abstract class Query {
        protected String table;
        protected java.util.List<String> columns = new java.util.ArrayList<>();
        protected java.util.List<String> conditions = new java.util.ArrayList<>();
        protected String orderBy;
        protected Integer limit;
        
        public abstract String build();
    }
    
    // SELECT query
    static class SelectQuery extends Query {
        @Override
        public String build() {
            StringBuilder sql = new StringBuilder("SELECT ");
            sql.append(columns.isEmpty() ? "*" : String.join(", ", columns));
            sql.append(" FROM ").append(table);
            if (!conditions.isEmpty()) {
                sql.append(" WHERE ").append(String.join(" AND ", conditions));
            }
            if (orderBy != null) {
                sql.append(" ORDER BY ").append(orderBy);
            }
            if (limit != null) {
                sql.append(" LIMIT ").append(limit);
            }
            return sql.toString();
        }
    }
    
    // Generic builder base class
    static abstract class QueryBuilder<T extends Query, B extends QueryBuilder<T, B>> {
        protected T query;
        
        protected abstract T createQuery();
        protected abstract B self();
        
        public QueryBuilder() {
            this.query = createQuery();
        }
        
        public B from(String table) {
            query.table = table;
            return self();
        }
        
        public B where(String condition) {
            query.conditions.add(condition);
            return self();
        }
        
        public B orderBy(String column) {
            query.orderBy = column;
            return self();
        }
        
        public B limit(int limit) {
            query.limit = limit;
            return self();
        }
        
        public T build() {
            if (query.table == null) {
                throw new IllegalStateException("Table is required");
            }
            return query;
        }
    }
    
    // SELECT query builder
    static class SelectQueryBuilder extends QueryBuilder<SelectQuery, SelectQueryBuilder> {
        @Override
        protected SelectQuery createQuery() {
            return new SelectQuery();
        }
        
        @Override
        protected SelectQueryBuilder self() {
            return this;
        }
        
        public SelectQueryBuilder select(String... columns) {
            query.columns.addAll(java.util.Arrays.asList(columns));
            return this;
        }
        
        // ✅ Lambda support for complex conditions
        public SelectQueryBuilder where(Consumer<ConditionBuilder> conditionBuilder) {
            ConditionBuilder cb = new ConditionBuilder();
            conditionBuilder.accept(cb);
            query.conditions.add(cb.build());
            return this;
        }
    }
    
    // Condition builder for complex WHERE clauses
    static class ConditionBuilder {
        private StringBuilder condition = new StringBuilder();
        
        public ConditionBuilder and(String condition) {
            if (this.condition.length() > 0) {
                this.condition.append(" AND ");
            }
            this.condition.append(condition);
            return this;
        }
        
        public ConditionBuilder or(String condition) {
            if (this.condition.length() > 0) {
                this.condition.append(" OR ");
            }
            this.condition.append(condition);
            return this;
        }
        
        public String build() {
            return condition.toString();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Builder: SQL Query Builder ===");
        
        // ✅ Fluent interface with inheritance
        SelectQuery query1 = new SelectQueryBuilder()
            .select("id", "name", "email")
            .from("users")
            .where("age > 18")
            .where("status = 'active'")
            .orderBy("name")
            .limit(10)
            .build();
        
        System.out.println("Query 1: " + query1.build());
        
        // ✅ Lambda support for complex conditions
        SelectQuery query2 = new SelectQueryBuilder()
            .select("*")
            .from("orders")
            .where(cb -> cb
                .and("status = 'pending'")
                .or("status = 'processing'")
                .and("created_at > '2024-01-01'"))
            .orderBy("created_at DESC")
            .build();
        
        System.out.println("Query 2: " + query2.build());
        
        // ✅ Benefits:
        // 1. Type-safe builder inheritance
        // 2. Fluent interface with method chaining
        // 3. Lambda support for complex scenarios
        // 4. Reusable base builder
        // 5. Extensible for different query types
    }
}

