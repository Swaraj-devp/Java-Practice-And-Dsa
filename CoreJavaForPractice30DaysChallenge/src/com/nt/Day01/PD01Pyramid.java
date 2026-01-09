package com.nt.Day01;

public class PD01Pyramid {

	public static void main(String[] args) {

		int n = 10;

		for (int i = 1; i <= n; i++) {
			for (int j = n; j > i; j--) {

				System.out.print(" ");
			}

			for (int k = 0; k < 2 * i - 1; k++) {

				System.out.print("*");
			}

			System.out.println();
		}
	}
}

//Pyramid     
