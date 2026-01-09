package com.nt.Day02;

public class A01CompareTwoArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };

		int[] arr2 = { 1, 2, 3, 4, 5, 6, 7 };

		boolean istrue = false;

		System.out.println("Both arrays are equals : " + istrue);

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == arr2[i]) {

				istrue = true;
			} else {

				istrue = false;
			}
		}
	}
}
