package com.nt.ArrayPractice;

public class Arr10LargestSumContigiousArray {

	public static void main(String[] args) {

		int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };

		int result = maxSubArraySum(arr);

		System.out.println("Maximum Sum of Contiguous Subarray: " + result);

	}

	private static int maxSubArraySum(int[] arr) {

		int sum = 0;

		int max_Sum = arr[0];

		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];

			if (sum > max_Sum) {

				max_Sum = sum;
			}

			if (sum < 0) {

				sum = 0;
			}

		}

		return max_Sum;
	}
}
