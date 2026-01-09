package com.nt.Queue;

public class Main {

	public static void main(String[] args) {

		SimpleQueue queue = new SimpleQueue(5);

		queue.enqueue(200);
		queue.enqueue(300);

		queue.display();

		queue.enqueue(400);

		queue.enqueue(50);

		queue.display();
		System.out.println("deleted element " + queue.dequeue());

		queue.enqueue(10);
		queue.enqueue(15);

		queue.display();

	}
}
