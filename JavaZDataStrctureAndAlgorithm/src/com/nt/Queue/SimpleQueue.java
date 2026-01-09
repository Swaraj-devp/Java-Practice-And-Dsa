package com.nt.Queue;

public class SimpleQueue {

	// Array to store data
	private int[] queue;

	// Front end
	private int front;

	private int rear;

	private int capacity;

	public SimpleQueue(int capacity) {

		this.capacity = capacity;
		this.queue = new int[capacity];

		this.front = 0;
		this.rear = -1;

	}

	// insert data at rear :Enqueue

	public void enqueue(int data) {

		if (rear == capacity - 1) {

			System.out.println("Queue IS Full");

			return;
		}
		rear++;

		queue[rear] = data;

		System.out.println(data + " Data is inserted");

	}

	// Dequeue at front end means remove element

	public int dequeue() {

		if (front > rear) {

			System.out.println("Queue is empty");
			return -1;
		}

		int data = queue[front];
		front++;

		return data;

	}
	
	//peek 
	
	public int peek() {
		
		if (front>rear) {
			
			System.out.println("Queue Is Empty");
			
			return -1;
			
		}
		
		return queue [front];
		
	}
	
	//Display elements
	
	public void display() {
		
		if (front>rear) {
			
			System.out.println("Queue Is Empty");
			return;
		}
		
		for (int i = front; i <= rear; i++) {
			
			System.out.print(queue[i]+" ");
		}
		System.out.println();
	}

}
