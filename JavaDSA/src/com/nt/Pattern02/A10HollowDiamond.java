package com.nt.Pattern02;

public class A10HollowDiamond {

	public static void main(String[] args) {

		int n = 5;
		for (int i = 1; i <= n; i++) {

			// Inner loop for spaces (before the stars)
			for (int j = i; j < n; j++) {
				System.out.print(" ");
			}

			// Inner loop for stars and spaces within the row
			for (int k = 1; k <= (2 * i - 1); k++) {
				// Print star if it's the first or last position in the row, or the last row
				if (k == 1 || k == (2 * i - 1)) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}

			// Move to the next line after each row
			System.out.println();
		}
		
		for (int i = n-1; i > 0; i--) {

			// Inner loop for spaces (before the stars)
			for (int j = n; j >i; j--) {
				System.out.print(" ");
			}

			// Inner loop for stars and spaces within the row
			for (int k = 1; k <= (2 * i - 1); k++) {
				// Print star if it's the first or last position in the row, or the last row
				if (k == 1 || k == (2 * i - 1)) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}

			// Move to the next line after each row
			System.out.println();
		}
	}
}
