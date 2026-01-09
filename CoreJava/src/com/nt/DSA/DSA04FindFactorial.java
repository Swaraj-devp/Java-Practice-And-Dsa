package com.nt.DSA;

import java.util.Scanner;

public class DSA04FindFactorial {

	// Iterative method to find factorial
	public static long factorialIterative(int n) {
		long result = 1;
		for (int i = 1; i <= n; i++) {
			result *= i;
		}
		return result;
	}

	// Recursive method to find factorial
	public static long factorialRecursive(int n) {
		if (n <= 1) {
			return 1;
		}
		return n * factorialRecursive(n - 1);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a number to find its factorial: ");
		int n = scanner.nextInt();

		// Finding factorial using iterative approach
		System.out.println("Iterative Factorial of " + n + " is: " + factorialIterative(n));

		// Finding factorial using recursive approach
		System.out.println("Recursive Factorial of " + n + " is: " + factorialRecursive(n));

		scanner.close();

	}

}
