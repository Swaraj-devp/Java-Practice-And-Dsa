package com.nt.Day01;

public class S06FirstNonRepeatingCharacter {

	public static void main(String[] args) {

		String str = "swaraj";

		char result = findFirstNonRepeatingCharcter(str);

		if (result != '\0') {

			System.out.println("The first non-repeating character is: " + result);
		} else {
			System.out.println("No non-repeating character found.");
		}

	}

	private static char findFirstNonRepeatingCharcter(String str) {

		int[] charCount = new int[256];

		// first pass :Count occurenece of each character]

		for (int i = 0; i < str.length(); i++) {

			charCount[str.charAt(i)]++;

		}

		// second pass :Find the charcter with count 1

		for (int i = 0; i < str.length(); i++) {

			if (charCount[str.charAt(i)] == 1) {

				return str.charAt(i);
			}

		}

		// Return a special character if no non-repeating character exists
		return '\0'; // Null character indicates no result
	}

}
