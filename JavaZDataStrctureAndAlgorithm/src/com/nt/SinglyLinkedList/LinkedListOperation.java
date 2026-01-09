package com.nt.SinglyLinkedList;

public class LinkedListOperation {
	Node head = null;

	// Insert at the beginning

	// opearations :it does not depend on the length of the list
	// Time Complexity : O(1)
	public void insertAtBeginning(int item) {
		Node newNode = new Node(item);
		if (head == null) {
			head = newNode;
		} else {
			newNode.next = head; // Fix: Link new node to current head
			head = newNode;
		}
	}

	// Insert at the end

	// last insert :operation----->Depends on the length
	// time Complexity :-O(n);
	public void insertAtEnd(int item) {
		Node newNode = new Node(item);
		if (head == null) {
			head = newNode;
			return;
		}

		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}

	// Insert at specific position

	// Opearations: Depends on the length of list
	// Time Complexity : O(n)
	public void insertAtPosition(int position, int item) {
		if (position < 0) {
			System.out.println("Invalid Position");
			return;
		}

		Node newNode = new Node(item);

		if (position == 0) {
			newNode.next = head;
			head = newNode;
			return;
		}

		Node tempNode = head;
		int index = 0;

		while (tempNode != null && index < position - 1) {
			tempNode = tempNode.next;
			index++;
		}

		if (tempNode == null) {
			System.out.println("Position out of bounds");
			return;
		}

		newNode.next = tempNode.next;
		tempNode.next = newNode;
	}

	// Print linked list data
	// depends on the length of the data

	public void printData() {
		if (head == null) {
			System.out.println("Linked List is empty");
			return;
		}

		Node temp = head;
		while (temp != null) { // Fix: while condition corrected
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("Null");
	}

	// delete from begining

	// O(1)
	public void deleteFirst() {

		if (head == null) {

			System.out.println("List is empty ,no nodes to delete");

			return;
		}

		head = head.next;

	}

	// delete from last

	// opeartions :depends on the length of the list

	// O(1)

	public void deleteLast() {

		if (head == null) {

			System.out.println("List is empty");

			return;
		}
		if (head.next == null) {

			head = null;
			return;
		}

		Node temp = head;

		while (temp.next.next != null) {

			temp = temp.next;
			temp.next = null;
		}

	}

	// delete from specific postion
	// O(1)
	// depends on the length

	public void deleteSpecific(int postion) {

		if (head == null) {

			System.out.println("List is empty");

			return;
		}
		if (postion == 0) {
			head = head.next;
			return;

		}

		Node temp = head;

		for (int i = 0; i < postion - 1 && temp != null; i++) {

			temp = temp.next;

			if (temp == null || temp.next == null) {

				System.out.println("Postion is out of bound");
				return;
			}

			temp.next = temp.next.next;

		}
	}

	// Search data
	// 0(1)
	// depends on the data and length of list
	public boolean serchData(int data) {

		Node temp = head;

		while (temp != null) {

			if (temp.data == data) {

				return true;
			}

		}
		return false;

	}

}
