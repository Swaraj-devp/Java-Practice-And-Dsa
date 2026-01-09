package com.nt.Day02;

public class A30PrintDiamondWithNumbers {

	public static void main(String[] args) {

		int n = 4; // Number of rows for the top half
		// Top half of the diamond
		for (int i = 1; i <= n; i++) {
			// Print leading spaces
			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}
			// Print increasing numbers
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			// Print decreasing numbers
			for (int j = i - 1; j >= 1; j--) {
				System.out.print(j);
			}
			System.out.println(); // Move to the next line
		}

		// Bottom half of the diamond
		for (int i = n - 1; i >= 1; i--) {
			// Print leading spaces
			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}
			// Print increasing numbers
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			// Print decreasing numbers
			for (int j = i - 1; j >= 1; j--) {
				System.out.print(j);
			}
			System.out.println(); // Move to the next line
		}

	}
}
