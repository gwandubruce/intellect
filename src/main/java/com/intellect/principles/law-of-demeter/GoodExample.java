package com.intellect.principles.law.of.demeter;

/**
 * GOOD EXAMPLE: Law of Demeter
 * 
 * Story: Only talk to immediate friends, not strangers
 */
public class GoodExample {
    
    static class Address {
        private String city;
        
        public Address(String city) {
            this.city = city;
        }
        
        public String getCity() {
            return city;
        }
    }
    
    static class Person {
        private Address address;
        
        public Person(Address address) {
            this.address = address;
        }
        
        // ✅ GOOD: Expose method instead of exposing internal object
        public String getCity() {
            return address.getCity();  // Talk to immediate friend only
        }
    }
    
    static class Company {
        private Person employee;
        
        public Company(Person employee) {
            this.employee = employee;
        }
        
        // ✅ GOOD: Use exposed method, don't chain
        public String getEmployeeCity() {
            return employee.getCity();  // Talk to immediate friend
            // NOT: employee.getAddress().getCity() - that's talking to stranger!
        }
    }
    
    public static void main(String[] args) {
        System.out.println("✅ Law of Demeter:");
        System.out.println("Only talk to immediate friends");
        System.out.println("Don't chain through multiple objects");
    }
}

