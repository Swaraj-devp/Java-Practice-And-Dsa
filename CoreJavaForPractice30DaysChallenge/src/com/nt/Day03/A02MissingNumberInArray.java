package com.nt.Day03;

public class A02MissingNumberInArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 5, 6, 7, 8 };

		int n = arr.length + 1;

		int expectedSum = n * (n + 1) / 2;

		int actualSum = 0;

		for (int num : arr) {

			actualSum += num;

		}

		int missingNumber = expectedSum - actualSum;

		System.out.println("Missing number in arraY IS :" + missingNumber);
	}
}
