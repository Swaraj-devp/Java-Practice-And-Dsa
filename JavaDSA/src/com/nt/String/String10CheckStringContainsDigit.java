package com.nt.String;

public class String10CheckStringContainsDigit {

	public static void main(String[] args) {

		String str1 = "123456";
		String str2 = "12a45";

		System.out.println("Does \"" + str1 + "\" contain only digits? " + containsOnlyDigits(str1));
		System.out.println("Does \"" + str2 + "\" contain only digits? " + containsOnlyDigits(str2));
	}

	private static boolean containsOnlyDigits(String str) {
		if (str == null || str.isEmpty()) {
			return false; // A null or empty string does not contain only digits
		}
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch < '0' || ch > '9') { // Check if the character is not a digit
				return false;
			}
		}

		return true; // All characters are digits
	}
}
