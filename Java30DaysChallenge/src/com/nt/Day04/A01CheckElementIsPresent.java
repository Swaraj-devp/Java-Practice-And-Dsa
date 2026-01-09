package com.nt.Day04;

import java.util.Scanner;

public class A01CheckElementIsPresent {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 6, 7 };

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number");
		int target = sc.nextInt();

		boolean isPresnt = false;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == target) {

				isPresnt = true;
				break;
			}

		}

		if (isPresnt) {

			System.out.println("Element is present in your array    :" +target);
		} else {

			System.out.println("Element is not present in your array");
		}

	}
}
