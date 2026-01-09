package com.nt.Arrays;

import java.util.Scanner;

public class Array03 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size here");
		int size = sc.nextInt();
		int numbers[] = new int[size];
		for (int i = 0; i < size; i++) {

			numbers[i] = sc.nextInt();

		}
		System.out.println("Enter x here");
		int x = sc.nextInt();

		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] == x) {

				System.out.println("x found at index :" + i);
			} else {

				System.err.println("x not found");
			}
		}
	}
}