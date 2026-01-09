package com.nt.PracticeQuestions;

public class PrintNumbers {

	
	public static void main(String[] args) {
		
		
		//print 10 to 1 
		
		int n=10;
		
		printNumber(n);
		System.out.println();
		
		//print 1 to 10 
		
		
		printNumber2(n);
		
		
	}

	private static void printNumber2(int n) {
		
		if (n==1) {
			
			System.out.print(n+" ");
		}else {
			
			printNumber2(n-1);
		
			System.out.print(n+" ");
		}
		
	}

	private static void printNumber(int n) {
		
		//base condition : when we terminate the program
		
		if (n==1) {
			
			//true
			
			System.out.print(n);
		}else {
			
			System.out.print(n+" ");
			
			printNumber(n-1);
			
		}
		
		
		
	}
}
