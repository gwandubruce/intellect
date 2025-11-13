package com.intellect.springboot.advanced;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

/**
 * AOP (Aspect-Oriented Programming) EXAMPLE
 * 
 * Demonstrates cross-cutting concerns with AOP
 * 
 * Analogy: Cross-cutting concerns like logging, security - apply to many methods
 */
@Aspect
@Component
public class AOPExample {
    
    // Pointcut: Define where to apply advice
    @Pointcut("execution(* com.intellect.springboot.advanced.*.*(..))")
    public void serviceMethods() {}
    
    // Before advice: Execute before method
    @Before("serviceMethods()")
    public void beforeMethod() {
        System.out.println("Before method execution - Logging");
    }
    
    // After advice: Execute after method
    @After("serviceMethods()")
    public void afterMethod() {
        System.out.println("After method execution - Cleanup");
    }
    
    // Around advice: Execute before and after
    @Around("serviceMethods()")
    public Object aroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("Before: " + joinPoint.getSignature().getName());
        
        Object result = joinPoint.proceed();  // Execute actual method
        
        long duration = System.currentTimeMillis() - start;
        System.out.println("After: " + joinPoint.getSignature().getName() + 
                         " took " + duration + "ms");
        
        return result;
    }
    
    // AfterReturning: Execute after successful return
    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void afterReturning(Object result) {
        System.out.println("Method returned: " + result);
    }
    
    // AfterThrowing: Execute after exception
    @AfterThrowing(pointcut = "serviceMethods()", throwing = "error")
    public void afterThrowing(Throwable error) {
        System.out.println("Exception thrown: " + error.getMessage());
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. Aspect: Module that encapsulates cross-cutting concern
 * 2. Pointcut: Where to apply advice
 * 3. Advice: What to do (before, after, around)
 * 4. Join Point: Point in execution where advice is applied
 * 5. Cross-cutting: Concerns that affect multiple modules
 */

