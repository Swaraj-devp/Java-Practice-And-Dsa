package com.nt.Array;

import java.util.Arrays;

public class Array188RemoveDuplicates {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 3, 2, 5, 6, 7, 4 };

		// Step 1: Sort the array
		Arrays.sort(arr);

		// Step 2: Remove duplicates
		int j = 0;

		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] != arr[i + 1]) {
				arr[j++] = arr[i];
			}
		}
		arr[j++] = arr[arr.length - 1];

		// Step 3: Print the result
		for (int i = 0; i < j; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
