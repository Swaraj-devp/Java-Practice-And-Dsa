package com.nt.ArrayPractice;

import java.util.Arrays;

public class Arr12RemoveDuplicates {

	public static void main(String[] args) {

		int[] arr = { 1, 3, 4, 2, 4, 5, 6, 2, 4, 5, 6, 7, 2, 6, 8, 5, 2 };

		Arrays.sort(arr);

		int unique = 0;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] != arr[i + 1]) {

				arr[unique++] = arr[i];
			}

		}

		arr[unique++] = arr[arr.length - 1];

		System.out.println();

		for (int i = 0; i < unique; i++) {

			System.out.print(arr[i] + " ");
		}

	}
}
