package com.nt.Sorting;

public class Sorting04MergeSort {

	// This method merges two sorted halves of the array into a single sorted array.
	public static void conquer(int[] arr, int startIndex, int mid, int endIndex) {

		// Temporary array to hold the merged result
		int merged[] = new int[endIndex - startIndex + 1];

		int idx1 = startIndex; // Starting index for the left half
		int idx2 = mid + 1; // Starting index for the right half
		int x = 0; // Index for the merged array

		// Merge elements from the two halves into 'merged' in sorted order
		while (idx1 <= mid && idx2 <= endIndex) {
			if (arr[idx1] <= arr[idx2]) { // If element in left half is smaller
				merged[x++] = arr[idx1++]; // Add it to merged array and move left index
			} else { // If element in right half is smaller
				merged[x++] = arr[idx2++]; // Add it to merged array and move right index
			}
		}

		// If there are remaining elements in the left half, add them to 'merged'
		while (idx1 <= mid) {
			merged[x++] = arr[idx1++];
		}

		// If there are remaining elements in the right half, add them to 'merged'
		while (idx2 <= endIndex) {
			merged[x++] = arr[idx2++];
		}

		// Copy the merged elements back to the original array
		for (int i = 0, j = startIndex; i < merged.length; i++, j++) {
			arr[j] = merged[i];
		}
	}

	// This method recursively divides the array into two halves until each part has
	// one element
	public static void divide(int arr[], int startIndex, int endIndex) {
		// Base case: if starting index is greater than or equal to ending index, return
		if (startIndex >= endIndex) {
			return;
		}

		// Calculate the middle index
		int mid = startIndex + (endIndex - startIndex) / 2;

		// Recursively divide the left half
		divide(arr, startIndex, mid);

		// Recursively divide the right half
		divide(arr, mid + 1, endIndex);

		// Merge the two halves after they are sorted
		conquer(arr, startIndex, mid, endIndex);
	}

	public static void main(String[] args) {
		int[] arr = { 6, 3, 9, 5, 2, 8 }; // Sample array to sort
		int n = arr.length; // Get the length of the array

		// Call the divide function to start the merge sort
		divide(arr, 0, n - 1);

		// Print the sorted array
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

		System.out.println(); // New line after printing the array
	}
}
