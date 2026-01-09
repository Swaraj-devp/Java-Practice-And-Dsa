package com.nt.Day01;

public class D01SmallestElement {

	public static void main(String[] args) {

		int[] arr = { 11, 11, 2, 2, 3, 4, 56, 65 };

		int min = arr[0];

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] < min) {

				min = arr[i];
			}
		}

		System.out.println(min);
	}

}
