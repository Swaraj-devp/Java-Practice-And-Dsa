package com.nt.Day05;

public class A01InsertionSort {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 2, 3, 4, 2, 3, 4, 2, 3, 4, 2, 3, 4 };

		for (int i = 0; i < arr.length; i++) {

			int key = arr[i];

			int j = i - 1;

			while (j >= 0 && arr[j] > key) {

				arr[j + 1] = arr[j]; // Shft element to the Right

				j--;

			}

			arr[j + 1] = key; // place the key in correct postion

		}

		System.out.print("Sorted Array  : ");

		for (int num : arr) {

			System.out.print(num + " ");
		}
	}
}
