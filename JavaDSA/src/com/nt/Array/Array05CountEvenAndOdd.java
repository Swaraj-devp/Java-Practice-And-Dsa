package com.nt.Array;

public class Array05CountEvenAndOdd {

	/*
	 * 5. Count the number of even and odd elements in an array. Input: [1, 2, 3, 4,
	 * 5] Output: Even: 2, Odd: 3
	 */

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };

		int oddCount = 0;

		int evenCount = 0;

		for (int num : arr) {

			if (num % 2 == 0) {

				evenCount++;

				System.out.println(num);
			}

			else {

				oddCount++;
			}

		}
		System.out.println("Even: " + evenCount + ", Odd: " + oddCount);

	}

}
