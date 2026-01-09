package com.nt.impDsa;

public class Dsa13CommonElements {

//	 Find Common Elements in Two Arrays
//	 Write a Java program to find the common elements between two arrays.

	public static void main(String[] args) {

		int[] array1 = { 1, 2, 3, 4, 5 };
		int[] array2 = { 3, 4, 6, 7 };

		// Find and print common elements
		System.out.println("Common elements are:");
		for (int i = 0; i < array1.length; i++) {
			for (int j = 0; j < array2.length; j++) {
				if (array1[i] == array2[j]) {
					System.out.print(array1[i] + " ");
					break; // Avoid duplicate prints
				}
			}
		}
	}
}
