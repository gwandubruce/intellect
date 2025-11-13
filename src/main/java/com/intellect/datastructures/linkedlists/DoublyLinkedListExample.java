package com.intellect.datastructures.linkedlists;

/**
 * DOUBLY LINKED LIST EXAMPLE
 * 
 * Analogy: Two-way street - can go forward and backward
 * 
 * Each node has reference to both next and previous node
 */
public class DoublyLinkedListExample {
    
    static class Node {
        int data;
        Node next;
        Node prev;
        
        Node(int data) {
            this.data = data;
        }
    }
    
    static class DoublyLinkedList {
        Node head;
        Node tail;
        
        // Insert at head: O(1)
        public void insertAtHead(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = tail = newNode;
                return;
            }
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        
        // Insert at end: O(1) - faster than singly linked list!
        public void insertAtEnd(int data) {
            Node newNode = new Node(data);
            if (tail == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        
        // Delete: O(1) if we have node reference
        public void delete(Node node) {
            if (node == null) return;
            
            if (node.prev != null) {
                node.prev.next = node.next;
            } else {
                head = node.next;  // Deleting head
            }
            
            if (node.next != null) {
                node.next.prev = node.prev;
            } else {
                tail = node.prev;  // Deleting tail
            }
        }
        
        // Print forward
        public void printForward() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " <-> ");
                current = current.next;
            }
            System.out.println("null");
        }
        
        // Print backward
        public void printBackward() {
            Node current = tail;
            while (current != null) {
                System.out.print(current.data + " <-> ");
                current = current.prev;
            }
            System.out.println("null");
        }
    }
    
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtHead(3);
        list.insertAtHead(2);
        list.insertAtHead(1);
        list.insertAtEnd(4);
        
        System.out.print("Forward: ");
        list.printForward();
        
        System.out.print("Backward: ");
        list.printBackward();
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Each node has next and prev pointers
 * 2. Can traverse both directions
 * 3. O(1) insert/delete at both ends
 * 4. More memory (extra pointer per node)
 */

