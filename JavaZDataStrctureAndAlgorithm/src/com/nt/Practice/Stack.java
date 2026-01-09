package com.nt.Practice;

public class Stack {

	private int[] array;

	private int maxSize;

	private int top = 0;
	
	//constructor

	public Stack(int size) {

		this.maxSize = size;
		array = new int[maxSize];
		top = -1;

	}

	// check empty

	public boolean isEmpty() {

		return top == -1;
	}

	// push the data into stack

	public void push(int data) {

		if (top == maxSize - 1) {

			System.out.println("Stack is Full");
			return;
		}

		else {

			top++;
			array[top] = data;
		}

	}

	// pop operations

	public int pop() {

		if (isEmpty()) {

			System.out.println("Stack is Empty");
			return -1;
		}

		else {

			int popElement = array[top];
			top--;
			return popElement;
		}

	}

	// peek operation

	public int peek() {

		if (isEmpty()) {

			System.err.println("Stack is Empty");

			return -1;
		} else {

			return array[top];
		}
	}

	// display

	public void displayElement() {

		if (isEmpty()) {

			System.out.println("Stack is empty");

			return;
		}

		for (int i = 0; i <= top; i++) {

			System.out.print(array[i] + " ");
		}

		System.out.println();
	}

}
