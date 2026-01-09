package com.nt.CollectionFramework;

//All code from scratch
// Imports the built-in `LinkedList` class from Java's standard library.


public class LinkedList01FromScratch {
	Node head;
	
	private int size;
	
	public LinkedList01FromScratch() {
		
		this.size=0;
	}

	// Nested class representing a node in the custom linked list.
	class Node {
		String data; // Data stored in the node.
		Node next; // Reference to the next node in the list.

		// Constructor to initialize a node with data and null `next` reference.
		public Node(String data) {
			this.data = data;
			this.next = null;
			size++;
		}
	}

	// Reference to the head (start) of the linked list.

	// Method to add a new node at the beginning of the linked list.
	public void addFirst(String data) {
		Node newNode = new Node(data); // Create a new node with the given data.
		if (head == null) { // If the list is empty, set the new node as the head.
			head = newNode;
			return;
		}
		newNode.next = head; // Link the new node to the current head.
		head = newNode; // Update the head to point to the new node.
	}

	// Method to add a new node at the end of the linked list.
	public void addLast(String data) {
		Node newNode = new Node(data); // Create a new node with the given data.
		if (head == null) { // If the list is empty, set the new node as the head.
			head = newNode;
			return;
		}
		Node currNode = head; // Start from the head.
		while (currNode.next != null) { // Traverse to the last node.
			currNode = currNode.next;
		}
		currNode.next = newNode; // Link the last node's `next` to the new node.
	}

	// Method to print all nodes in the linked list.
	public void printList() {
		if (head == null) { // If the list is empty, print "null".
			System.out.println("null");
			return;
		}
		Node currNode = head; // Start from the head.
		while (currNode != null) { // Traverse through the list.
			System.out.print(currNode.data + " -> "); // Print each node's data.
			currNode = currNode.next; // Move to the next node.
		}
		System.out.println("null"); // Indicate the end of the linked list.
	}

	// delete first

	public void deletFirst() {

		if (head == null) {

			System.out.println("the list is empty");
			return;
		}

		size--;
		head = head.next;
	}

	// delete Last

	public void deleteLast() {

		if (head == null) {

			System.out.println("the list is empty");
			return;
		}

		size--;
		if (head.next == null) {

			head = null;
			return;
		}
		Node secondLast = head;
		Node lastNode = head.next;// head.next =null ->lastNode=null

		while (lastNode.next != null) {// null.neaxt

			lastNode = lastNode.next;

			secondLast = secondLast.next;
		}

		secondLast.next = null;

	}

	public int getSize() {
		
		return size;
		
		
	}
	
	//reverse the list
	
	
	public void reverseIterator() {
		
		if (head==null||head.next==null) {
			
			return;
		}
		Node prevNode =head;
		
		Node currNode =head.next;
		
		while (currNode !=null) {
			
			Node nextNode =currNode.next;
			
			currNode.next = prevNode;
			
			
			//update
			
			prevNode=currNode;
			
			currNode=prevNode;
			
			
		}
		
		head.next=null;
		
		head=prevNode;
		
		
	}
	// Main method: Entry point for the program.
	public static void main(String[] args) {
		LinkedList01FromScratch list = new LinkedList01FromScratch(); // Create an instance of the custom linked list.

		list.addFirst("A"); // Add "A" at the beginning of the list.
		list.addFirst("is"); // Add "is" at the beginning of the list.

		list.printList(); // Print the current state of the linked list.

		list.addLast("list"); // Add "list" at the end of the linked list.
		list.printList(); // Print the updated linked list.

		list.addFirst("this");
		list.printList();

		list.deletFirst();
		list.printList();

		list.deleteLast();
		list.printList();
		
		list.getSize();
		
		System.out.println(list.getSize());
		
		list.addFirst("a");
		
		
		System.out.println(list.getSize());
		
		
		list.reverseIterator();
		list.printList();
		

	}
}
