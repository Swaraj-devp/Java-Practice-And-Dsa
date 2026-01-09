package com.nt.Day01;

public class A01FindMaxAndMin {

	public static void main(String[] args) {

		int[] arr = { 2, 3, 4, 5, 6, 7, 9 };

		int max = arr[0];

		int min = arr[0];

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {

				max = arr[i];

			}

			if (arr[i] < min) {

				min = arr[i];
			}
		}

		System.out.println("Largest Element From Array is : " + max);
		System.out.println("Smallest Element From Array is :" + min);
	}
}