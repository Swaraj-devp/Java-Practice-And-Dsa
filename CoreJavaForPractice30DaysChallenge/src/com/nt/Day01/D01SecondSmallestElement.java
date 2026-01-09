package com.nt.Day01;

public class D01SecondSmallestElement {

	public static void main(String[] args) {

		int[] arr = { 1, 1, 2, 2, 3, 4, 56, 65 };

		int min = Integer.MAX_VALUE, secondMin = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] < min) {

				secondMin = min;

				min = arr[i];
			} else if (arr[i] < secondMin && arr[i] != min) {

				secondMin = arr[i];
			}

		}
		System.out.println(secondMin);

	}
}
