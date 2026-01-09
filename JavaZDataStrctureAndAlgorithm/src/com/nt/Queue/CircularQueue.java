package com.nt.Queue;

public class CircularQueue {

	private int[] queue;
	private int front;

	private int rear;

	private int size;

	private int capacity;

	public CircularQueue(int capacity) {

		queue = new int[capacity];
		front = 0;
		rear = -1;

		size = 0;

		this.capacity = capacity;
	}

	// insert an element

	public void enqueue(int data) {

		if (size == capacity) {

			System.out.println("Queue is Full");
			return;
		}
		// capacity =10
		// rear (9+1)%10 ====>0

		rear = (rear + 1) % capacity;
		queue[rear] = data;
		size++;

	}

	// delete an element from front

	public int dequeue() {

		if (size == 0) {

			System.out.println("Queue is EMpty");
			return -1;
		}

		// actual delete operation

		int data = queue[front];
		front = (front + 1) % capacity;

		size--;
		return data;
	}
	
	
	//retrun no of element
	
	public int size() {
		return this.size;
	}
	
	//Display
	
	public void display() {
		
		if (this.size==0) {
			
			System.out.println("Queue Is Empty");
			
			return ;
		}
		for (int i = 0; i <size; i++) {
			
			int data =queue[(front+i)%capacity];
			
			System.out.print(data+" ");
		}
		
		System.out.println();
		
	}
}
