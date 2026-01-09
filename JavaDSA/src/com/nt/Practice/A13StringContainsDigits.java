package com.nt.Practice;

public class A13StringContainsDigits {

	public static void main(String[] args) {

		String str = "abcde123";

		boolean containsDigits = false;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			// Check if the character is a digit
			if (ch >= '0' && ch <= '9') {
				containsDigits = true;
				System.out.println("Digit found: " + ch);
			}
		}

		// Print the final result
		if (containsDigits) {
			System.out.println("The string contains digits.");
		} else {
			System.out.println("The string does not contain any digits.");
		}
	}
}
