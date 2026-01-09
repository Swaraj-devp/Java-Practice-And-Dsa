package com.nt.Pattern01;

public class Pattern11SolidRhombus {

	public static void main(String[] args) {
//		
//		    *****
//		   *****
//		  *****
//		 *****
//		*****
		int n =5;
		//for Outer Loop
		for (int i = 1; i <=n; i++) {
			
			//spaces
			
			for (int j = 1; j <=n-i; j++) {
				
				System.out.print(" ");
			}
			
			//stars
			
			for (int j = 1; j <=5; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
