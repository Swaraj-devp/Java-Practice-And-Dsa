package com.nt.Day03;

public class A01MoveZeroTolast {

	public static void main(String[] args) {

		int[] arr = { 0, 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9 };

		int index = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0) {

				int temp = arr[i];
				arr[i] = arr[index];

				arr[index] = temp;

				index++;

			}
		}

		System.out.print("Array after moving Zeros");

		for (int num : arr) {

			System.out.print(num + " ");
		}
	}
}
