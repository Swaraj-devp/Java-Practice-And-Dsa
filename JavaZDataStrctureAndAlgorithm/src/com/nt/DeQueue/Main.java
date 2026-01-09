package com.nt.DeQueue;

public class Main {
	public static void main(String[] args) {
		DeQueue dq = new DeQueue(5);

		dq.insertRear(10);
		dq.insertRear(20);
		dq.insertFront(500);
		dq.insertFront(200);
		dq.insertRear(700);

		dq.display();

		
		
		
		System.out.println("Size "+ dq.size());
		
		dq.insertFront(10);
		
		System.out.println("rear data" +dq.getRear());
		
		
		System.out.println("Front data "+dq.getFront());
	
		System.out.println("Front Deleted  "+ dq.deleteFront());
		
		dq.display(); 
		System.out.println("Rear Deleted "+  dq.deleteRear());

		dq.display(); 
		
	}
}
