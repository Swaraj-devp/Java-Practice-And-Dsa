package com.nt.Array;

public class Array10CheckArraySortedOrNot {

	/*
	 * Check if an array is sorted. Input: [1, 2, 3, 4, 5] Output: True
	 */

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };
	
		boolean  result =isSorted(arr);
		
		System.out.println("Is the array sorted? " + result);

	}

	public static boolean isSorted(int[] arr) {

		for (int i = 0; i < arr.length-1; i++) {

			if (arr[i] > arr[i + 1]) {

				return false;
			}
		}

		return true;

	}
}
