package com.nt.InterviewAsked;

import java.util.Arrays;

public class A01RemoveDuplicatesArray {

	public static void main(String[] args) {

		int[] arr = { 1, 22, 33, 44, 55, 66, 55, 33, 66, 78, 98, 90, 87 };

		int unique = 0;

		Arrays.sort(arr);

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] != arr[i + 1]) {

				arr[unique++] = arr[i];
			}

		}
			arr[unique++] = arr[arr.length - 1];

		

		for (int i = 0; i < unique; i++) {

			System.out.print(arr[i] + " ");
		}

	}

}
