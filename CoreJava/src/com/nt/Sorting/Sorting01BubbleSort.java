package com.nt.Sorting;

public class Sorting01BubbleSort {

	public static void printArray(int arr[]) {
		for (int i = 0; i < arr.length; i++) {

			System.out.print(arr[i] + " ");
		}

	}

	public static void main(String[] args) {
		int arr[] = { 7, 8, 3, 1, 2, 15, 17, 32, 14, 6, 13, 9, 11 };

		// time complexit =O(n^2)
		// bubble sort

		for (int i = 0; i < arr.length - 1; i++) { // n-1

			for (int j = 0; j < arr.length - i - 1; j++) {
				// Sort In Ascending Order

				//for descending order do only one  change for the " if (arr[j] < arr[j + 1]) "  
				if (arr[j] > arr[j + 1]) {

					// swap

					int temp = arr[j];

					arr[j] = arr[j + 1];
					arr[j + 1] = temp;

				}
			}
		}
		printArray(arr);

	}
}
