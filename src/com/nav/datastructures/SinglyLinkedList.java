package com.nav.datastructures;

/**
 * Singly Linked List implementation supporting tail insertion, head deletion, and traversal.
 * <p>
 * Time Complexity: O(1) append and deleteFirst, O(n) display | Space Complexity: O(n)
 */
public class SinglyLinkedList {

    private Node head;
    private Node tail;
    private int length;

    private static class Node {
        private final int value;
        private Node next;

        Node(int value) {
            this.value = value;
        }
    }

    /**
     * Appends a new value to the end of the list in O(1) time.
     *
     * @param value integer value to append
     */
    public void add(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    /**
     * Removes the first node from the list if non-empty.
     */
    public void deleteFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
        length--;
        if (head == null) {
            tail = null;
        }
    }

    /**
     * Returns the current number of nodes in the list.
     *
     * @return list size
     */
    public int size() {
        return length;
    }

    /**
     * Prints the linked list nodes from head to tail.
     */
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    /**
     * Demonstrates linked list insertion, deletion, and display.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.display();

        list.deleteFirst();
        list.display();
        System.out.println("Size: " + list.size());
    }
}
