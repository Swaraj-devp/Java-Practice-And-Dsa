package com.nt.Arrays;

public class Star01 {

	public static void main(String[] args) {

		int n = 10;

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= n; j++) {

				if (i == 1 && j <= 5) {
					System.out.print(j);
				} else if (i == 2 && j <= 4) {

					System.out.print("*");
				}

				else if (i == 3 && j >= 6 && j <= 8) {

					System.out.print(j);
				}

				else if (i == 4 && j <= 2) {

					System.out.print("*");
				}

				else if (i == 5 && j == 1) {

					System.out.print(9);
				}

			}
			System.out.println();
		}
	}
}
