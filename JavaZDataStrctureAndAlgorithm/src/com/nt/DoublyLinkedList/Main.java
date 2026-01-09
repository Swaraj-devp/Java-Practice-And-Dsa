package com.nt.DoublyLinkedList;

public class Main {

	public static void main(String[] args) {

		DoublyLinkedList list = new DoublyLinkedList();

		list.addFront(10);
		list.addEnd(30);
		list.addEnd(56);
		list.addFront(22);
		list.addEnd(20);

		list.displayBackward();

		list.displayForward();

		System.out.println("Delete element");
		list.deleteEnd();
		list.deleteFront();

		System.out.println("After Deleted element");

		list.displayBackward();

		list.displayForward();

	}
}
