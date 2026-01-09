package com.nt.PracticeQuestions;

public class Sum1to10 {

	
	public static void main(String[] args) {
		
		int n =10;
		int result =sumNum(n);
		System.out.println("Sum of 1 to 10 "+result);
	}

	private static int sumNum(int n) {
	
		if (n==1) {
			
			return 1;
		}else {
			
			return n+sumNum(n-1);
		}
	}
}
