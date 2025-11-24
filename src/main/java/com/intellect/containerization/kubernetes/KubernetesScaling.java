package com.intellect.containerization.kubernetes;

/**
 * KUBERNETES SCALING
 * 
 * Memory Aid: "Auto-Scaler" - Automatically adjusts resources based on demand
 * 
 * Key Concepts:
 * 1. Manual Scaling - kubectl scale command
 * 2. Horizontal Pod Autoscaler (HPA) - Scale pods based on metrics
 * 3. Vertical Pod Autoscaler (VPA) - Adjust resource requests/limits
 * 4. Cluster Autoscaler - Scale nodes
 * 5. Metrics - CPU, memory, custom metrics
 * 
 * Benefits:
 * - Automatic scaling
 * - Cost optimization
 * - Performance optimization
 * - Resource efficiency
 */
public class KubernetesScaling {
    
    /**
     * ✅ GOOD: Manual Scaling
     */
    static class ManualScalingExample {
        
        public void manualScaling() {
            // ✅ GOOD: Scale deployment
            // kubectl scale deployment myapp-deployment --replicas=5
            
            // ✅ GOOD: Scale based on current replicas
            // kubectl scale deployment myapp-deployment --replicas=10 --current-replicas=3
        }
    }
    
    /**
     * ✅ GOOD: Horizontal Pod Autoscaler (HPA)
     */
    static class HPAExample {
        
        public void horizontalPodAutoscaler() {
            // ✅ GOOD: HPA based on CPU
            /*
            apiVersion: autoscaling/v2
            kind: HorizontalPodAutoscaler
            metadata:
              name: myapp-hpa
            spec:
              scaleTargetRef:
                apiVersion: apps/v1
                kind: Deployment
                name: myapp-deployment
              minReplicas: 2
              maxReplicas: 10
              metrics:
              - type: Resource
                resource:
                  name: cpu
                  target:
                    type: Utilization
                    averageUtilization: 70
            */
            
            // ✅ HPA metrics:
            // - CPU utilization
            // - Memory utilization
            // - Custom metrics
            // - External metrics
        }
    }
    
    /**
     * ✅ GOOD: HPA with Multiple Metrics
     */
    static class HPAMultipleMetricsExample {
        
        public void hpaMultipleMetrics() {
            // ✅ GOOD: CPU and memory
            /*
            apiVersion: autoscaling/v2
            kind: HorizontalPodAutoscaler
            metadata:
              name: myapp-hpa
            spec:
              scaleTargetRef:
                apiVersion: apps/v1
                kind: Deployment
                name: myapp-deployment
              minReplicas: 2
              maxReplicas: 10
              metrics:
              - type: Resource
                resource:
                  name: cpu
                  target:
                    type: Utilization
                    averageUtilization: 70
              - type: Resource
                resource:
                  name: memory
                  target:
                    type: Utilization
                    averageUtilization: 80
            */
        }
    }
    
    /**
     * ✅ GOOD: Vertical Pod Autoscaler (VPA)
     */
    static class VPAExample {
        
        public void verticalPodAutoscaler() {
            // ✅ GOOD: VPA
            /*
            apiVersion: autoscaling.k8s.io/v1
            kind: VerticalPodAutoscaler
            metadata:
              name: myapp-vpa
            spec:
              targetRef:
                apiVersion: apps/v1
                kind: Deployment
                name: myapp-deployment
              updatePolicy:
                updateMode: "Auto"
            */
            
            // ✅ VPA modes:
            // - Off: Only recommendations
            // - Initial: Set on pod creation
            // - Auto: Update running pods
            // - Recreate: Recreate pods with new resources
        }
    }
    
    /**
     * ✅ GOOD: Cluster Autoscaler
     */
    static class ClusterAutoscalerExample {
        
        public void clusterAutoscaler() {
            // ✅ GOOD: Cluster autoscaler
            // # Automatically adds/removes nodes
            // # Based on pod scheduling needs
            // # Cloud provider specific
            
            // ✅ Use cases:
            // - Pending pods can't be scheduled
            // - Nodes underutilized
            // - Cost optimization
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Autoscaling
     */
    static class NoAutoscalingAntiPattern {
        
        public void noAutoscaling() {
            // ❌ BAD: Fixed replica count
            /*
            spec:
              replicas: 3  # Fixed, never changes
            */
            
            // ❌ PROBLEM:
            // - Over-provisioning (waste)
            // - Under-provisioning (poor performance)
            // - Manual intervention required
            // - Not cost-effective
            
            // ✅ GOOD: Use HPA
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Aggressive Scaling
     */
    static class AggressiveScalingAntiPattern {
        
        public void aggressiveScaling() {
            // ❌ BAD: Too aggressive
            /*
            spec:
              minReplicas: 1
              maxReplicas: 1000  # Too high
              metrics:
              - type: Resource
                resource:
                  name: cpu
                  target:
                    averageUtilization: 50  # Too low threshold
            */
            
            // ❌ PROBLEM:
            // - Too many pods
            // - Cost explosion
            // - Resource exhaustion
            // - Unstable scaling
            
            // ✅ GOOD: Reasonable limits
            /*
            spec:
              minReplicas: 2
              maxReplicas: 10
              metrics:
              - type: Resource
                resource:
                  name: cpu
                  target:
                    averageUtilization: 70
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kubernetes Scaling ===\n");
        System.out.println("1. Manual scaling");
        System.out.println("2. Horizontal Pod Autoscaler (HPA)");
        System.out.println("3. HPA with multiple metrics");
        System.out.println("4. Vertical Pod Autoscaler (VPA)");
        System.out.println("5. Cluster Autoscaler");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SCALING TYPES:
 * - Manual: kubectl scale
 * - HPA: Horizontal (more pods)
 * - VPA: Vertical (more resources per pod)
 * - Cluster: More nodes
 * 
 * HPA METRICS:
 * - CPU utilization
 * - Memory utilization
 * - Custom metrics
 * - External metrics
 * 
 * BEST PRACTICES:
 * 1. Use HPA for automatic scaling
 * 2. Set reasonable min/max replicas
 * 3. Use appropriate thresholds
 * 4. Monitor scaling behavior
 * 5. Test scaling under load
 */

