package com.nt.Day02;

public class A05FindPirsOfArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7,8};

		int target = 7;

		System.out.print("Paies With Summ " + target + " :");

		for (int i = 0; i < arr.length; i++) {

			for (int j = i+1; j < arr.length; j++) {

				if (arr[i] + arr[j] == target) {

					System.out.print(arr[i] + " + " + arr[j]+" ,");

				}
			}
		}

	}
}
