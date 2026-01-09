package com.nt.Day05;

import java.util.Scanner;

public class A02FirstOccurenceIndex {

	public static void main(String[] args) {

		int[] arr = { 5, 3, 8, 3, 9, 3 };

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a Number to search : ");

		int target = sc.nextInt();

		int index = -1; // default index if not found

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == target) {

				index = i; // Store the index

				break;

			}
		}

		if (index != -1) {

			System.out.println(target + " First Appears at index : " + index);

		} else {

			System.out.println(target + " is not in the array. ");
		}

		sc.close();

	}
}
