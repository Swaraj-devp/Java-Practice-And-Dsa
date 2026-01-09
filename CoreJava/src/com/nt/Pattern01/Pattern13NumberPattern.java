package com.nt.Pattern01;

public class Pattern13NumberPattern {

	public static void main(String[] args) {
		
//	     1 
//	    2 2 
//	   3 3 3 
//	  4 4 4 4 
//	 5 5 5 5 5 

		int n=5;
		//Outer Loop
		for (int i = 1; i<=n; i++) {
			//Spaces
			for (int j = 1; j<=n-i; j++) {
				System.out.print(" ");
			}
			
			//numbers ->print row number times
			for (int j = 1; j<=i; j++) {
				
				System.out.print(i+" ");
			}
			System.out.println();
			
		}
	}
}
