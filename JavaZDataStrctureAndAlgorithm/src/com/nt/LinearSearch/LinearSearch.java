package com.nt.LinearSearch;

import java.util.Scanner;

public class LinearSearch {

	// linear search
	public static int linearSearch(int array[], int target) {

		int index = -1;

		for (int i = 0; i < array.length; i++) {

			if (array[i] == target) {

				index = i;

				break;
			}
		}

		return index;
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

		// calling linear serch
		int foundIndex = linearSearch(arr, target);

		if (foundIndex == -1) {

			System.out.println("Element Not Found");
		}

		System.out.println("Element Found At index : " + foundIndex);

	}

}
