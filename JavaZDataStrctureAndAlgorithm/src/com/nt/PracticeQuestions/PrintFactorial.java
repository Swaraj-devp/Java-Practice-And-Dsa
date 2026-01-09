package com.nt.PracticeQuestions;

public class PrintFactorial {

	
	public static void main(String[] args) {
		
		int n =6;
	int factorial =	factorial(n);
		
		System.out.println(factorial);
	}

	private static int factorial(int n) {
		
		
		if (n==1) {
			
			return 1;
		}else {
			
			return n*factorial(n-1);
		}
		
	}
}
