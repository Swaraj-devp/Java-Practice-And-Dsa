package com.nt.Day02;

public class A10SortAnArray0s1sAnd2s {

	public static void main(String[] args) {
		int[] arr = { 2, 0, 2, 1, 1, 0, 2, 1, 0 };

		System.out.println("Original Array:");
		printArray(arr);

		sortColors(arr);

		System.out.println("Sorted Array:");
		printArray(arr);
	}

	// Dutch National Flag Algorithm
	public static void sortColors(int[] arr) {
		int low = 0, mid = 0, high = arr.length - 1;

		while (mid <= high) {
			switch (arr[mid]) {
			case 0:
				// Swap arr[low] and arr[mid], increment both
				swap(arr, low, mid);
				low++;
				mid++;
				break;
			case 1:
				// Move mid ahead
				mid++;
				break;
			case 2:
				// Swap arr[mid] and arr[high], decrement high
				swap(arr, mid, high);
				high--;
				break;
			}
		}
	}

	// Swap function
	private static void swap(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}

	// Utility function to print array
	public static void printArray(int[] arr) {
		for (int num : arr) {
			System.out.print(num + " ");
		}
		System.out.println();
	}

}
