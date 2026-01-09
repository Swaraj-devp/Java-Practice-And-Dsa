package com.nt.Day01;

public class A05SecondLargestElement {

	public static void main(String[] args) {

		int[] arr = { 2, 3, 4, 5, 6, 7, 8,8, 10 };

		int max = Integer.MIN_VALUE, secondMax = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {

				secondMax = max;

				max = arr[i];

			} else if (arr[i] > secondMax && arr[i] != max) {
				secondMax = arr[i];
			}
		}
		  System.out.println("Second largest element: " + secondMax);
	}
}
