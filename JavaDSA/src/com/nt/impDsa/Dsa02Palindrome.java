package com.nt.impDsa;

import java.util.Scanner;

public class Dsa02Palindrome {

	/*
	 * Palindrome Check Write a Java function to check if a string is a palindrome
	 * (reads the same forward and backward).
	 */
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String here");
		String str = sc.nextLine();

	String reverseStr = reverseString(str);
//		System.out.println("Reversed string: " + reverseStr);
//
//		// For finding string is palindrome or not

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
