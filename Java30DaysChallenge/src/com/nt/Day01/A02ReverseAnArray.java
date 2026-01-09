package com.nt.Day01;

public class A02ReverseAnArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };

		int temp;
		for (int i = 0; i < arr.length / 2; i++) {

			temp = arr[i]; // store arr[i] in temp varibale

			arr[i] = arr[arr.length - i - 1]; // Step 2: Overwrite arr[i] with arr[length-i-1]
			arr[arr.length - i - 1] = temp; // Step 3: Assign stored value from temp to arr[length-i-1]
		}

		System.out.print("Reversed Array");

		for (int num : arr) {
			System.out.print(num + " ");
		}
	}
}