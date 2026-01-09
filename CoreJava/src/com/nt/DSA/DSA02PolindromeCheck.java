package com.nt.DSA;

import java.util.Scanner;

public class DSA02PolindromeCheck {

	public static boolean isPalindrome(String str) {
		// Remove any non-alphanumeric characters and convert to lowercase
		str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

		// Initialize pointers at the start and end of the string
		int left = 0;
		int right = str.length() - 1;

		// Compare characters from both ends
		while (left < right) {
			if (str.charAt(left) != str.charAt(right)) {
				return false; // If mismatch found, it's not a palindrome
			}
			left++;
			right--;
		}

		return true; // If no mismatches, it's a palindrome
	}

	public static void main(String[] args) {
		Scanner  sc = new Scanner(System.in);
		
		String testString = "A man, a plan, a canal, Panama";
		System.out.println("Is the string a palindrome? " + isPalindrome(testString));
	}

}
