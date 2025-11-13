package com.intellect.principles.law.of.demeter;

/**
 * BAD EXAMPLE: Violating Law of Demeter
 * 
 * Story: Talking to strangers (friends of friends)
 */
public class BadExample {
    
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
        
        // ❌ BAD: Exposing internal object
        public Address getAddress() {
            return address;
        }
    }
    
    static class Company {
        private Person employee;
        
        public Company(Person employee) {
            this.employee = employee;
        }
        
        // ❌ BAD: Talking to stranger (friend's friend)
        public String getEmployeeCity() {
            return employee.getAddress().getCity();  // Violates LoD!
            // employee is friend, but address is stranger (friend's friend)
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Law of Demeter Violation:");
        System.out.println("Talking to stranger (friend's friend)");
        System.out.println("Tightly coupled to internal structure");
    }
}

