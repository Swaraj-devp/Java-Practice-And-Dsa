package com.nt.CollectionFramework;

public class Queue01Scratch {

    static class Queue {

        int arr[];
        int size;
        int rear = -1;
        int front = -1;

        Queue(int n) {
            arr = new int[n];
            this.size = n;
        }

        // Check if the queue is empty
        public boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        // Check if the queue is full
        public boolean isFull() {
            return (rear + 1) % size == front;
        }

        // Enqueue
        public void add(int data) {
            if (isFull()) {
                System.out.println("Queue is full");
                return;
            }

            if (front == -1) {
                front = 0;
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        // Dequeue
        public int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int result = arr[front];
            if (rear == front) { // If the queue becomes empty
                rear = front = -1;
            } else {
                front = (front + 1) % size;
            }
            return result;
        }

        // Peek
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(6);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);

        System.out.println(q.remove()); // Removes 1
        q.add(7); // Adds 7
        System.out.println(q.remove()); // Removes 2
        q.add(8); // Adds 8

        while (!q.isEmpty()) {
            System.out.println(q.peek()); // Prints front element
            q.remove(); // Removes front element
        }
    }
}
