package com.nt.Pattern01;

public class Pattern05RotatedBy180DG {

	public static void main(String[] args) {
//		
//	         *
//	        **
//	       ***
//	      ****
//	     *****
//	    ******
//	   *******
//	  ********
//	 *********
//	**********
		int n=10;
		
		//outer Loop
		for (int i=1; i <=n; i++) {
			
			//Inner Loop
			for (int j=1; j <=n-i; j++) {
				System.out.print(" "); //for the print space 
			}
			//Nested Inner Loop
			for (int j = 1; j<= i; j++) {
				System.out.print("*");
			}
			//For the next line
			System.out.println();
		}
	}
}
