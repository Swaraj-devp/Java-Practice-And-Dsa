package com.nt.CollectionFramework;

public class Queue02UsingLinkedList {

    // Define a Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Define a Queue class
    static class Queue {
        Node head = null; // Front of the queue
        Node tail = null; // Rear of the queue

        // Check if the queue is empty
        public boolean isEmpty() {
            return head == null;
        }

        // Enqueue (add to the queue)
        public void add(int data) {
            Node newNode = new Node(data);

            if (tail == null) {
                // If the queue is empty
                head = tail = newNode;
                return;
            }

            // Add the new node to the end of the queue and update tail
            tail.next = newNode;
            tail = newNode;
        }

        // Dequeue (remove from the queue)
        public int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int result = head.data;
            head = head.next; // Move head to the next node

            if (head == null) {
                // If the queue becomes empty, set tail to null
                tail = null;
            }

            return result;
        }

        // Peek (get the front element without removing it)
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return head.data;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println(q.remove()); // Removes 1
        q.add(6); // Adds 6
        System.out.println(q.remove()); // Removes 2
        q.add(7); // Adds 7

        while (!q.isEmpty()) {
            System.out.println(q.peek()); // Prints the front element
            q.remove(); // Removes the front element
        }
    }
}
