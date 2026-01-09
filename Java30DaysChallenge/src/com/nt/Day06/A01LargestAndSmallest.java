package com.nt.Day06;

public class A01LargestAndSmallest {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };

		int max = arr[0];

		int min = arr[0];


		for (int i = 0; i < arr.length; i++) {

			if (max < arr[i]) {

				max = arr[i];
			}

			if (min > arr[i]) {

				min = arr[i];
			}

		}

		System.out.println("Largest Element From array is : " + max);

		System.out.println("Smallest Element from array is : " + min);
	}
}
