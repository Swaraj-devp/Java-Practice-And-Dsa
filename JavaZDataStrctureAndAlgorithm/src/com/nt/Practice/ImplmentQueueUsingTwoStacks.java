package com.nt.Practice;

public class ImplmentQueueUsingTwoStacks {

	// stack 1 for enQueue

	private Stack stack1;

	// stack 2 for Dequeue

	private Stack stack2;

	private int size;

	public ImplmentQueueUsingTwoStacks(int size) {

		this.size = size;

		stack1 = new Stack(this.size);

		stack2 = new Stack(this.size);
	}

	public void enQueue(int data) {

		this.stack1.push(data);
	}

	public int deQueue() {

		if (stack1.isEmpty() && stack2.isEmpty()) {

			System.out.println("Queue is empty");

			return -1;
		} else {

			if (stack2.isEmpty()) {

				while (!stack1.isEmpty()) {

					stack2.push(stack1.pop());
				}
			}

			return stack2.pop();
		}
	}

	public int peek() {

		if (stack1.isEmpty() && stack2.isEmpty()) {

			System.out.println("Queue is empty");

			return -1;
		}
		if (stack2.isEmpty()) {
			while (!stack1.isEmpty()) {

				stack2.push(stack1.pop());
			}
		}
		
		return stack2.peek();
	}
	
	public boolean isEmpty() {
		
		return stack1.isEmpty() &&stack2.isEmpty();
	}
	
	
	public void displayElement() {
	    if (isEmpty()) {
	        System.out.println("Queue is empty");
	        return;
	    }

	    // Create a temporary stack to hold reversed elements
	    Stack tempStack = new Stack(size);

	    // Move elements from stack2 to tempStack (these are the front elements)
	    while (!stack2.isEmpty()) {
	        tempStack.push(stack2.pop());
	    }

	    // Print elements from tempStack (front of queue)
	    while (!tempStack.isEmpty()) {
	        int val = tempStack.pop();
	        System.out.print(val + " ");
	        stack2.push(val); // Restore the elements back to stack2
	    }

	    // Print elements from stack1 (back of queue)
	    Stack tempStack1 = new Stack(size);
	    while (!stack1.isEmpty()) {
	        tempStack1.push(stack1.pop());
	    }
	    while (!tempStack1.isEmpty()) {
	        int val = tempStack1.pop();
	        System.out.print(val + " ");
	        stack1.push(val); // Restore elements back to stack1
	    }

	    System.out.println();
	}

	public static void main(String[] args) {
		
		System.out.println("creating queue");
		
		ImplmentQueueUsingTwoStacks quTwoStacks = new ImplmentQueueUsingTwoStacks(3);
		
		quTwoStacks.enQueue(20);
		
		quTwoStacks.enQueue(30);
		
		quTwoStacks.enQueue(40);
		
		
		System.out.println("Dequeued Element "+quTwoStacks.deQueue());
		
		System.out.println("Dequeued Element"+quTwoStacks.deQueue());
		
		quTwoStacks.displayElement();
		
	}
	
}
