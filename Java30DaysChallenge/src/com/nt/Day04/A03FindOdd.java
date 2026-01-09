package com.nt.Day04;

public class A03FindOdd {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };

		int oddCount = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] % 2 != 0) {

				oddCount++;

				System.out.println("Index is : " + i + " And Element is   " + arr[i]);
			}
		}

		System.out.println("Count is : " + oddCount);
	}

}
