package com.nt.BinarySearch;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

	public static int binarySearch(int arr[], int target) {

		int low = 0;

		int high = arr.length - 1;

		while (low <= high) {

			// find mid element

			int midIndex = low + (high - low) / 2;

			if (arr[midIndex] == target) {

				return midIndex;
			}

			if (target < arr[midIndex]) {

				high = midIndex - 1;
			}

			if (target > arr[midIndex]) {

				low = midIndex + 1;
			}

		}

		return -1;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter Array of Value one by one");

		for (int i = 0; i < size; i++) {

			arr[i] = sc.nextInt();

		}

		// input target elemnt

		System.out.println("Enter target element");
		int target = sc.nextInt();

		Arrays.sort(arr);
		// calling Binary serch
		int foundIndex = binarySearch(arr, target);

		if (foundIndex == -1) {

			System.out.println("Element Not Found");
		}

		System.out.println("Element Found At index : " + foundIndex);

	}
}