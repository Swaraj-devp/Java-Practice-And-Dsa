package com.nt.CircularLinkedList;

public class CircularLinkedList {

	private Node head;
	private Node tail;

	public CircularLinkedList() {
		this.head = null;
		this.tail = null;
	}

	// Add front

	// Add data item to front

	public void addFront(int data) {

		Node newNode = new Node(data);

		if (head == null) {

			this.head = newNode;
			this.tail = newNode;

			head.next = head;

			head.prev = head;

		} else {

			newNode.next = head;

			newNode.prev = tail;

			head.prev = newNode;

			tail.next = newNode;

			head = newNode;

		}
	}

	// add the data item to end

	public void addEnd(int data) {

		Node newNode = new Node(data);

		if (tail == null) {
			this.head = newNode;
			this.tail = newNode;
			head.next = head;

			head.prev = head;

		} else {

			newNode.prev = tail;

			newNode.next = head;

			tail.next = newNode;

			head.prev = newNode;

			tail = newNode;
		}

	}

	// delete from front

	public void deleteFront() {

		if (head == null) {

			System.out.println("List is empty");
			return;
		}
		if (head == tail) {

			head = null;
			tail = null;
		} else {

			head = head.next;
			head.prev = tail;
			tail.next = head;
		}
	}

	// delete from end

	public void deleteEnd() {

		if (tail == null) {

			System.out.println("List is Empty");

			return;
		}

		if (head == tail) {

			tail = null;
			head = null;
		} else {

			tail = tail.prev;
			tail.next = head;
			head.prev = tail;
		}
	}

	// Display Forward

	public void displayForward() {

		if (head == null) {

			System.out.println("List is empty");

			return;
		}

		Node temp = head;

		do {

			System.out.print(temp.data + " ");
			temp = temp.next;
		} while (temp != head);

		System.out.println();
	}
	
	//display backward
	
	public void displayBackward() {
		if (tail==null) {
			
			System.out.println("List is empty");
			return;
		}
		
		
			Node temp =tail;
		do {
			
			
			System.out.print(temp.data+" ");
			temp =temp.prev;
					;
		} while (temp!=tail);
		
		System.out.println();
	}

	
	public boolean serchData(int data) {
	    if (head == null) {
	        System.out.println("List is empty");
	        return false;
	    }

	    Node temp = head;
	    
	    do {
	        if (temp.data == data) {
	            System.out.println("Data is found");
	            return true;
	        }
	        temp = temp.next;
	    } while (temp != head);

	    System.out.println("Data is not Found");
	    return false;
	}

	public void insertAtPosition(int position, int item) {
	    if (position < 0) {
	        System.out.println("Invalid Position");
	        return;
	    }

	    Node newNode = new Node(item);

	    // Case 1: Insert at the beginning
	    if (position == 0) {
	        if (head == null) {
	            head = newNode;
	            tail = newNode;
	            head.next = head; // Circular connection
	            head.prev = head;
	        } else {
	            newNode.next = head;
	            newNode.prev = tail;
	            tail.next = newNode;
	            head.prev = newNode;
	            head = newNode;
	        }
	        return;
	    }

	    // Case 2: Insert at a specific position
	    Node tempNode = head;
	    int index = 0;

	    do {
	        if (index == position - 1) {
	            newNode.next = tempNode.next;
	            newNode.prev = tempNode;
	            tempNode.next.prev = newNode;
	            tempNode.next = newNode;
	            if (tempNode == tail) {
	                tail = newNode; // Update tail if inserted at last
	            }
	            return;
	        }
	        tempNode = tempNode.next;
	        index++;
	    } while (tempNode != head);

	    System.out.println("Position out of bounds");
	}

	// Print circular linked list data
	public void printData() {
	    if (head == null) {
	        System.out.println("Linked List is empty");
	        return;
	    }

	    Node temp = head;
	    do {
	        System.out.print(temp.data + " -> ");
	        temp = temp.next;
	    } while (temp != head);
	    System.out.println("(Back to Head)");
	}


}
