package com.nt.PracticeQuestions;

public class FibonacciSeries {

	public static void main(String[] args) {
		
		for (int i = 0; i <=10; i++) {
			
			System.out.print(fibonacci(i)+" ");
		}
		
		System.out.println();
		System.out.println("Second method");
		
		
		printFibonacci(10);
	}

	//second method
	private static int fibonacci(int n) {
		
		
		if (n==0) {
			
			return 0;
		}
		if (n==1) {
			
			return 1;
		}
		
		return fibonacci(n-1)+fibonacci(n-2);
	}
	
	
	//first method 
	private static void printFibonacci(int item) {
		
		if (item==0) {
			System.out.print(fibonacci(0)+" ");
			
		
		}else {
			
			printFibonacci(item-1);
			int fibonacciAtIndex = fibonacci(item);
			
			System.out.print(fibonacciAtIndex+" ");
		}
	}
}
