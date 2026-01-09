package com.nt.Day06;

public class A03FindSum {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };

		int sum = 0;

		for (int num : arr) {

			sum += num;

		}

		System.out.println("Sum of Array is : " + sum);
	}
}
