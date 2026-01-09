package com.nt.Array;

public class Array03ReverseElement {

	/*
	 * . Reverse the elements of an array. Input: [1, 2, 3, 4, 5] Output: [5, 4, 3,
	 * 2, 1]
	 */

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };

		for (int i = 0; i < arr.length / 2; i++) {
			int temp = arr[i];

			arr[i] = arr[arr.length - i - 1];
			arr[arr.length - i - 1] = temp;
		}

		System.out.print("reversed array:");

		for (int num : arr) {
			System.out.print(num + " ");
		}
	}
	
	

	/*
	 * for (int i =arr.length -1; i>=0; i--) {
	 * 
	 * 
	 * System.out.print(arr[i]+" "); }
	 */

}
