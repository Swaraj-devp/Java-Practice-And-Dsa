package com.nt.Pattern02;

public class A12PrintNumbersWithStars {

	
	public static void main(String[] args) {
		
	

		  int n = 5; // Number of rows

	        for (int i = 1; i <= n; i++) { 
	        	
	            for (int j = 1; j <= i; j++) {
	            	
	                System.out.print(j+ "*"); // Print number followed by a star
	            }
	            System.out.println(); // Move to the next line
	        }

	}


}
