package com.nt.MostlyAsked;

import java.util.Scanner;

public class A04FindFactorial {

//	4. Find Factorial
//	Write a Java program to find the factorial of a number using both recursive and iterative approaches.

	
	public static void main(String[] args) {
		
		  Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a number to find its factorial:");
	        int n = sc.nextInt();

	        System.out.println("\nFactorial using Iterative Approach:");
	        System.out.println("Factorial of " + n + " is: " + factorialIterative(n));

	        System.out.println("\nFactorial using Recursive Approach:");
	        System.out.println("Factorial of " + n + " is: " + factorialRecursive(n));

	        sc.close();
	    }

	    // Method to calculate factorial iteratively
	    public static int factorialIterative(int n) {
	        if (n < 0) {
	            System.out.println("Factorial is not defined for negative numbers.");
	            return -1;
	        }

	        int factorial = 1;
	        for (int i = 1; i <= n; i++) {
	            factorial *= i;
	        }
	        return factorial;
	    }

	    // Method to calculate factorial recursively
	    public static int factorialRecursive(int n) {
	        if (n < 0) {
	            System.out.println("Factorial is not defined for negative numbers.");
	            return -1;
	        }
	        if (n == 0 || n == 1) {
	            return 1; // Base case
	        }
	        return n * factorialRecursive(n - 1); // Recursive call
	    }
	
}
