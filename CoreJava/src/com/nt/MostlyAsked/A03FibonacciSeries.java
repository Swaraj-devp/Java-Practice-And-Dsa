package com.nt.MostlyAsked;

import java.util.Scanner;

public class A03FibonacciSeries {

//	3. Fibonacci Series
//	Write a program to print the Fibonacci series up to n numbers, both iteratively and recursively.

	public static void main(String[] args) {
		
		  Scanner sc = new Scanner(System.in);

	        System.out.println("Enter the number of terms for the Fibonacci series:");
	        int n = sc.nextInt();

	        //Calls the printFibonacciIteratively method to compute and display the Fibonacci series iteratively.
	        System.out.println("\nFibonacci Series using Iterative Approach:");
	        printFibonacciIteratively(n);
	        
//	        Uses a loop to print the Fibonacci series using the fibonacciRecursive method.
//	        The loop runs from 0 to n-1.

	        System.out.println("\n\nFibonacci Series using Recursive Approach:");
	        for (int i = 0; i < n; i++) {
	            System.out.print(fibonacciRecursive(i) + " ");
	        }

	        sc.close();
	    }

	public static int fibonacciRecursive(int n) {
	
		 if (n <= 1) { //If n is 0 or 1, it directly returns n. This stops the recursion.
	            return n;
	        }
//		 Computes the nth Fibonacci number as the sum of the two preceding Fibonacci numbers.
//		 Recursively calls itself for n-1 and n-2.
	        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
	    }


	public static void printFibonacciIteratively(int n) {
		
		if (n <= 0) {//If n <= 0, displays an error message and exits the method.
            System.out.println("Please enter a positive number.");
            return;
        }

        int first = 0, second = 1; //Initializes the first two Fibonacci numbers: first: 0 (first Fibonacci number).  second: 1 (second Fibonacci number).
      
        

        if (n >= 1) {
            System.out.print(first + " ");//If n is at least 1, prints the first Fibonacci number (0).
           
        }
        if (n >= 2) {
            System.out.print(second + " ");// If n is at least 2, prints the second Fibonacci number (1).
        }

        for (int i = 2; i < n; i++) {//Starts from i = 2 (as the first two Fibonacci numbers are already printed).
            int next = first + second;  //Prints the next Fibonacci number.Updates the values of first and second to shift to the next step in the sequence.
            System.out.print(next + " ");
            first = second;
            second = next;
        }
    }
	
	
	
}
