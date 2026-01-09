package com.nt.Recursion;

public class Recursion {
	/*
	 * 
	 * Recursion is a programming technique where a function calls itself to solve a
	 * problem. It is often used to break down complex problems into smaller, more
	 * manageable subproblems of the same type.
	 */

	public static void printNum(int n) {

		// base condition :when this condition terminate

		if (n == 1) {

			System.out.println(1);
		} else {

			System.out.println(n);
			printNum(n - 1);
		}

	}

	public static void main(String[] args) {

		System.out.println("Program Started: ");

		printNum(5);
	}
}	/*
	 
	 1. Base Case: The condition that stops the recursion. Without a base case, the
	 					 function will call itself indefinitely, leading to a stack overflow error.
	 2. Recursive Case: The part where the function calls itself with a modified
	 					parameter to approach the base case.
	 */