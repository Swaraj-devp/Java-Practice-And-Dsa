package com.nt.CollectionFramework;
import java.util.Stack;

public class Queue03UsingTwoStacks {

    static class Queue {
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();

        // Enqueue (push an element into the queue)
        public void enqueue(int data) {
            // Push the element onto stack1
            stack1.push(data);
        }

        // Dequeue (remove the front element from the queue)
        public int dequeue() {
            if (stack1.isEmpty() && stack2.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            // If stack2 is empty, transfer elements from stack1 to stack2
            if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }

            // Pop the top element from stack2
            return stack2.pop();
        }

        // Peek (get the front element without removing it)
        public int peek() {
            if (stack1.isEmpty() && stack2.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            // If stack2 is empty, transfer elements from stack1 to stack2
            if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }

            // Return the top element from stack2
            return stack2.peek();
        }

        // Check if the queue is empty
        public boolean isEmpty() {
            return stack1.isEmpty() && stack2.isEmpty();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);

        System.out.println(q.dequeue()); // Removes 1
        System.out.println(q.peek());    // Shows 2
        q.enqueue(5);                    // Adds 5
        System.out.println(q.dequeue()); // Removes 2

        while (!q.isEmpty()) {
            System.out.println(q.dequeue());
        }
    }
}
