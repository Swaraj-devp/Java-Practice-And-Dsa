package com.nt.Pattern01;

public class Pattern15Diamond {

	public static void main(String[] args) {

//		    *
//		   ***
//		  *****
//		 *******
//		 *******
//		  *****
//		   ***
//		    *

		int n = 4;
		// Upper Hlaf
		// Outer Loop
		for (int i = 1; i <= n; i++) {

			// Spaces
			// Inner LOOP
			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			// stars

			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		// Lower Half

		for (int i = n; i >= 1; i--) {

			// Spaces

			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			// stars

			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
