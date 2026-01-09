package com.nt.Day02;

public class A02MissingNumberFromArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 6, 7, 8, 9,10 };

		int n = arr.length + 1;

		int sum = n * (n + 1) / 2;

		for (int num : arr) {

			sum -= num;
		}

		System.out.println("Missing Number : " + sum);

	}
}
