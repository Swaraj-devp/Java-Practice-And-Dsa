package com.nt.Queue;

public class CircularQueueMain {

	public static void main(String[] args) {

		CircularQueue queue = new CircularQueue(5);

		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(6);

		System.out.println("Size of the queue" + queue.size());

		queue.display();

		queue.enqueue(100);

		queue.display();

		queue.enqueue(50);

		queue.display();

		queue.enqueue(8000);

		System.out.println("Dequeue " + queue.dequeue());

		queue.display();
		
		System.out.println("size: "+queue.size());
		
		System.out.println("---------Enqueue Opeartion----------");
		


		queue.enqueue(7000);
		
		queue.display();
		
		queue.dequeue();
		
		queue.enqueue(3000);
		
		queue.display();
		
		
	}
}
