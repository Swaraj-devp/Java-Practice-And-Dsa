package com.nt.DoublyLinkedList;

public class DoublyLinkedList {

	private Node head;

	private Node tail;

	public DoublyLinkedList() {

		head = null;
		tail = null;
	}

	// add the data to the front

	public void addFront(int data) {
		Node newNode = new Node(data);

		if (head == null) {

			head = newNode;

			tail = newNode;

		} else {

			newNode.next = head;

			head.prev = newNode;

			head = newNode;
		}
	}

	// add the data to end(rear)

	public void addEnd(int data) {

		Node newNode = new Node(data);
		if (tail == null) {

			head = tail = newNode;

		} else {

			newNode.prev = tail;

			tail.next = newNode;
			tail = newNode;
		}

	}

	// delete front

	public void deleteFront() {

		if (head == null) {

			System.out.println("List is Empty");
		}

		if (head.next == null) {

			head = null;
			tail = null;

		} else {

			head = head.next;
			head.prev = null;
		}
	}

	public void deleteEnd() {

		if (tail == null) {

			System.out.println("List is Empty");
		}
		if (tail.prev == null) {

			head = tail = null;
		} else {

			tail = tail.prev;

			tail.next = null;
		}
	}
	
	//Display Backward
	
	public void displayBackward() {
		
		Node currentNode =tail;
		while (currentNode !=null) {
			
			System.out.print(currentNode.data+" ");
			
			currentNode =currentNode.prev;
		}
		
		System.out.println();
		
	}
	
	//display Forward
	
	public void displayForward() {
		
		Node currentNode =head;
		
		while (currentNode!=null) {
			
			System.out.print(currentNode.data+" ");
		  
			currentNode =currentNode.next;
		}
		
		System.out.println();
	}
}
