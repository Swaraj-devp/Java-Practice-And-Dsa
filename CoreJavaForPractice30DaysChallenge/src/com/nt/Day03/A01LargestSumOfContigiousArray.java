package com.nt.Day03;

import java.util.Arrays;

public class A01LargestSumOfContigiousArray {

	public static void main(String[] args) {

		int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };

		// optional for display subarray

		int[] result = maxSubArraySum(arr);

		System.out.println("Maximum Sum of Contiguous Subarray: " + result[0]);

		System.out
				.println("Contiguous Subarray: " + Arrays.toString(Arrays.copyOfRange(arr, result[1], result[2] + 1)));

	}

	private static int[] maxSubArraySum(int[] arr) {

		int sum = 0;

		int max_sum = arr[0];

		int start = 0, end = 0, tempStart = 0;

		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];

			if (sum > max_sum) {

				max_sum = sum;

				start = tempStart;
				end = i;
			}

			if (sum < 0) {

				sum = 0;

				tempStart = i + 1;
			}

		}
		return new int[] { max_sum, start, end };
	}
}
