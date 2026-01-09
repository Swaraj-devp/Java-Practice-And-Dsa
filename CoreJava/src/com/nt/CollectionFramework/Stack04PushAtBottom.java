package com.nt.CollectionFramework;

import java.util.Scanner;
import java.util.Stack;

public class Stack04PushAtBottom {

	public static void pushAtBottom(int data, Stack<Integer> s) {

		if (s.isEmpty()) {

			s.push(data);

			return;
		}
		int top = s.pop();

		pushAtBottom(data, s);
		s.push(top);

	}

	public static void reverse(Stack<Integer> s) {

		if (s.isEmpty()) {

			return;
		}
		int top = s.pop();

		reverse(s);

		pushAtBottom(top, s);

	}

	public static void main(String[] args) {

		Stack<Integer> s = new Stack<Integer>();

		s.push(1);
		s.push(2);
		s.push(3);
		s.push(4);
		s.push(5);
		
		

		System.out.println(s);

		System.out.println("enter element which we want to push at bottom");
		Scanner sc = new Scanner(System.in);

		// push element at bottom
		int element = sc.nextInt();
		pushAtBottom(element, s);

		reverse(s);
		while (!s.isEmpty()) {

			System.out.print(s.peek() + " ");

			s.pop();
		}
		s.push(7);
	}
}
