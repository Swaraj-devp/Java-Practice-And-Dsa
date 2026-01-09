package com.nt.pattern;

public class Pattern09 {

	public static void main(String[] args) {

		int n = 4;

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {

				System.out.print(" ");
			}
//way 2
			for (int k = n+5; k >(i*2); k--) {

				System.out.print("*");

			}
			//way 1 

//			for (int l = n - 1; l >= i; l--) {
//
//				System.out.print("*");
//			}

			System.out.println();
		}
	}
}
