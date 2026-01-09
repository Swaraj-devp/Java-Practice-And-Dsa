package com.nt.Day02;

public class A09MoveAllZeroEndOfTheArray {

	public static void main(String[] args) {

		int[] arr = { 0, 1, 9, 0, 3, 12, 0, 0, 6 }; // Sample array with zeros

		System.out.println("Original Array:");
		printArray(arr);

		// Call the method to move zeros to the end
		moveZeros(arr);

		System.out.println("Array After Moving Zeros to the End:");
		printArray(arr);
	}

	// Method to move all zeros to the end
	public static void moveZeros(int[] arr) {
		int count = 0; // Variable to track the position to move non-zero elements

		// Move non-zero elements to the beginning of the array
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				arr[count++] = arr[i]; // Place non-zero elements in the front
			}
		}

		// Fill remaining positions with zeroes
		while (count < arr.length) {
			arr[count++] = 0;
		}
	}

	// Utility method to print the array
	public static void printArray(int[] arr) {
		for (int num : arr) {
			System.out.print(num + " ");
		}
		System.out.println();

	}
	
	
//	public static void moveZerosOptimized(int[] arr) {
//	    int j = 0; // Position to swap non-zero elements
//
//	    for (int i = 0; i < arr.length; i++) {
//	        if (arr[i] != 0) {
//	            // Swap non-zero element with the first zero encountered
//	            int temp = arr[i];
//	            arr[i] = arr[j];
//	            arr[j] = temp;
//	            j++;
//	        }
//	    }
//	}
}
