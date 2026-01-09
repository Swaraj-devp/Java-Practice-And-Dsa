package com.nt.Stack;

public class StackUsingLinkedList {

	private Node top;

	public StackUsingLinkedList() {
		this.top = null;

	}
	// push operation

	public void push(int data) {

		Node node = new Node(data);

		node.next = top;

		top = node;

	}

	// pop

	public int pop() {

		if (isEmpty()) {

			System.out.println("List is Empty");

			return -1;
		} else {

			int value = top.data;

			top = top.next;
			return value;
		}
	}

	// peek

	public int peek() {

		if (isEmpty()) {

			System.out.println("List is Empty");

			return -1;
		} else {

			int value = top.data;

			return value;
		}
	}

	// display

	public void display() {

		if (isEmpty()) {

			System.out.println("Stack is Empty");
			return;
		} else {

			Node temp = top;

			while (temp != null) {

				System.out.print(temp.data + " ");

				temp = temp.next;
			}

			System.out.println();

		}

	}

	// isEmpty

	public boolean isEmpty() {

		if (this.top == null) {

			return true;

		} else {
			return false;

		}
	}

}
