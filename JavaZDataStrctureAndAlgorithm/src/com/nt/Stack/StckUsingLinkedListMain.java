package com.nt.Stack;

public class StckUsingLinkedListMain {

	public static void main(String[] args) {

		StackUsingLinkedList list = new StackUsingLinkedList();

		list.display();

		list.push(20);
		list.push(30);
		list.push(40);
		list.push(50);
		list.push(60);

		list.display();

		System.out.println(" Element from stack is poped"+list.pop());

		list.display();
		System.out.println(" Peek elemnt from stack"+list.peek());
		
		list.display();
	}
}
