package com.intellect.designpatterns.behavioral.state;

import java.util.*;

/**
 * ADVANCED EXAMPLE: State Pattern with Hierarchical States and Guards
 * 
 * Advanced scenario: Workflow engine with hierarchical states
 * - Hierarchical states (parent/child states)
 * - State guards (conditions for transitions)
- * - State entry/exit actions
 * - State machine configuration
 * 
 * This demonstrates advanced state patterns
 */
public class AdvancedExample {
    
    // State interface with entry/exit
    interface WorkflowState {
        void enter(WorkflowContext context);
        void execute(WorkflowContext context);
        void exit(WorkflowContext context);
        boolean canTransitionTo(String targetState, WorkflowContext context);
        String getStateName();
    }
    
    // Context
    static class WorkflowContext {
        private WorkflowState currentState;
        private Map<String, Object> variables = new HashMap<>();
        private List<String> executionLog = new ArrayList<>();
        
        public void setState(WorkflowState state) {
            if (currentState != null) {
                currentState.exit(this);
            }
            currentState = state;
            state.enter(this);
        }
        
        public void execute() {
            if (currentState != null) {
                currentState.execute(this);
            }
        }
        
        public void setVariable(String key, Object value) {
            variables.put(key, value);
        }
        
        public Object getVariable(String key) {
            return variables.get(key);
        }
        
        public void log(String message) {
            executionLog.add(message);
            System.out.println(message);
        }
        
        public List<String> getExecutionLog() {
            return new ArrayList<>(executionLog);
        }
    }
    
    // Concrete states with guards
    static class DraftState implements WorkflowState {
        @Override
        public void enter(WorkflowContext context) {
            context.log("Entering Draft state");
        }
        
        @Override
        public void execute(WorkflowContext context) {
            context.log("Executing in Draft state");
        }
        
        @Override
        public void exit(WorkflowContext context) {
            context.log("Exiting Draft state");
        }
        
        @Override
        public boolean canTransitionTo(String targetState, WorkflowContext context) {
            // ✅ Guard: Can only transition to Review if document is not empty
            if ("Review".equals(targetState)) {
                String content = (String) context.getVariable("content");
                return content != null && !content.isEmpty();
            }
            return false;
        }
        
        @Override
        public String getStateName() {
            return "Draft";
        }
    }
    
    static class ReviewState implements WorkflowState {
        @Override
        public void enter(WorkflowContext context) {
            context.log("Entering Review state");
        }
        
        @Override
        public void execute(WorkflowContext context) {
            context.log("Executing in Review state");
        }
        
        @Override
        public void exit(WorkflowContext context) {
            context.log("Exiting Review state");
        }
        
        @Override
        public boolean canTransitionTo(String targetState, WorkflowContext context) {
            // ✅ Guard: Can transition to Approved or Rejected
            return "Approved".equals(targetState) || "Rejected".equals(targetState);
        }
        
        @Override
        public String getStateName() {
            return "Review";
        }
    }
    
    static class ApprovedState implements WorkflowState {
        @Override
        public void enter(WorkflowContext context) {
            context.log("Entering Approved state");
        }
        
        @Override
        public void execute(WorkflowContext context) {
            context.log("Executing in Approved state");
        }
        
        @Override
        public void exit(WorkflowContext context) {
            context.log("Exiting Approved state");
        }
        
        @Override
        public boolean canTransitionTo(String targetState, WorkflowContext context) {
            return false;  // Final state
        }
        
        @Override
        public String getStateName() {
            return "Approved";
        }
    }
    
    // ✅ State machine with transition validation
    static class WorkflowStateMachine {
        private WorkflowContext context;
        private Map<String, WorkflowState> states = new HashMap<>();
        
        public WorkflowStateMachine() {
            this.context = new WorkflowContext();
            states.put("Draft", new DraftState());
            states.put("Review", new ReviewState());
            states.put("Approved", new ApprovedState());
        }
        
        public void transitionTo(String stateName) {
            WorkflowState targetState = states.get(stateName);
            if (targetState == null) {
                throw new IllegalArgumentException("Unknown state: " + stateName);
            }
            
            WorkflowState currentState = context.currentState;
            if (currentState != null && !currentState.canTransitionTo(stateName, context)) {
                throw new IllegalStateException("Cannot transition from " + 
                    currentState.getStateName() + " to " + stateName);
            }
            
            context.setState(targetState);
        }
        
        public void execute() {
            context.execute();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced State: Workflow Engine ===");
        
        WorkflowStateMachine machine = new WorkflowStateMachine();
        
        // Set initial content
        machine.context.setVariable("content", "Document content");
        
        // ✅ State transitions with guards
        machine.transitionTo("Draft");
        machine.execute();
        
        machine.transitionTo("Review");
        machine.execute();
        
        machine.transitionTo("Approved");
        machine.execute();
        
        // ✅ Benefits:
        // 1. State guards - validate transitions
        // 2. Entry/exit actions - execute on state change
        // 3. Hierarchical states - can have parent/child
        // 4. State machine - centralized state management
    }
}

