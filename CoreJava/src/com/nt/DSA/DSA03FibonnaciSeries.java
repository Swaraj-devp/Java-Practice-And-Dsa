package com.nt.DSA;

import java.util.Scanner;

public class DSA03FibonnaciSeries {

	
	    
	    // Iterative approach to print Fibonacci series
	    public static void printFibonacciIterative(int n) {
	        int num1 = 0, num2 = 1;
	        System.out.print("Iterative Fibonacci Series: " + num1 + " " + num2);

	        for (int i = 2; i < n; i++) {
	            int nextNum = num1 + num2;
	            System.out.print(" " + nextNum);
	            num1 = num2;
	            num2 = nextNum;
	        }
	        System.out.println();
	    }

	    // Recursive function to find the nth Fibonacci number
	    public static int fibonacciRecursive(int n) {
	        if (n <= 1) {
	            return n;
	        }
	        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
	    }

	    // Wrapper method to print Fibonacci series using recursion
	    public static void printFibonacciRecursive(int n) {
	        System.out.print("Recursive Fibonacci Series: ");
	        for (int i = 0; i < n; i++) {
	            System.out.print(fibonacciRecursive(i) + " ");
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter the number of terms for Fibonacci series: ");
	        int n = scanner.nextInt();
	        
	        // Print Fibonacci series iteratively
	        printFibonacciIterative(n);
	        
	        // Print Fibonacci series recursively
	        printFibonacciRecursive(n);
	        
	        scanner.close();
	    }
	

}
