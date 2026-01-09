package com.nt.Stack;

public class Main {

	public static void main(String[] args) {

		System.out.println("Stack Example");

		Stack stack = new Stack(4);

		stack.push(30);
		stack.push(40);
		stack.push(50);

		stack.displayElement();

		System.out.println("Removed (pop) Element : " + stack.pop());

		stack.displayElement();

		System.out.println("Remove Element From Stack " + stack.pop());

		stack.displayElement();

		System.out.println("Peeked Element from stack " + stack.peek());

		stack.displayElement();
	}

}
