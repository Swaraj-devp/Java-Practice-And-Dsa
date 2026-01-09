package com.nt.impDsa;

import java.util.Scanner;

public class Dsa01ReverseString {

	public static void main(String[] args) {

		/*
		 * 1. Reverse a String Write a Java program to reverse a given string without
		 * using any built-in functions.
		 */

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String here");
		String str = sc.nextLine();

		String reverseStr = reverseString(str);
		System.out.println("Reversed string: " + reverseStr);

		// For finding string is palindrome or not

		if (str.equals(reverseStr)) {

			System.out.println("The string is a palindrome.");
		} else {
			System.out.println("The string is not a palindrome.");
		}
		// end
		sc.close();
	}

	private static String reverseString(String str) {

		char[] charArray = str.toCharArray();

		int left = 0, right = charArray.length - 1;

		while (left < right) {

			char temp = charArray[left];

			charArray[left] = charArray[right];

			charArray[right] = temp;
			left++;
			right--;

		}
		return new String(charArray);
	}
}
