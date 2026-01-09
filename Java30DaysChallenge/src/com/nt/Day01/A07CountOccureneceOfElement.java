package com.nt.Day01;

public class A07CountOccureneceOfElement {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 4, 5, 6, 7, 7, 7, 8, 5, 4, 6, 5, 4, 2, 1, 1, 1 };

		// Array to track Visited Element
		boolean[] isVisited = new boolean[arr.length];

		System.out.println("Element Occurences");

		for (int i = 0; i < isVisited.length; i++) {

			// skip the if already counted

			if (isVisited[i]) {

				continue;
			}

			int count = 1; // intialize count for current element

			// compare the current element with rest of the array

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {

					count++;

					isVisited[j] = true;

				}
			}
			// Print the element and its count
			System.out.println(arr[i] + " occurs " + count + " times");

		}
	}
}
