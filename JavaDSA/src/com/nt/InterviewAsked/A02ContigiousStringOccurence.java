package com.nt.InterviewAsked;

public class A02ContigiousStringOccurence {

	public static void main(String[] args) {

		String str = "aaaaaavvvvddddswefcsadv";

		findMaxCountOccurence(str);

	}

	private static void findMaxCountOccurence(String str) {
		if (str == null || str.isEmpty()) {
			System.out.println("The string is empty.");
			return;
		}

		int maxCount = 1; // To keep track of the maximum contiguous count
		int currentCount = 1; // To count the current character's consecutive occurrences
		char maxChar = str.charAt(0); // Initialize the first character as the character with the max count
		char currentChar = str.charAt(0); // Initialize the first character as the current character

		for (int i = 1; i < str.length(); i++) {
			if (str.charAt(i) == currentChar) {
				// If the character is the same as the previous one, increment the current count
				currentCount++;
			} else {
				// If the character is different, check if the current count is greater than
				// maxCount
				if (currentCount > maxCount) {
					maxCount = currentCount;
					maxChar = currentChar; // Update the max character
				}

				// Reset the count and update the current character
				currentChar = str.charAt(i);
				currentCount = 1;
			}
		}

		// After the loop, check the last character's count
		if (currentCount > maxCount) {
			maxCount = currentCount;
			maxChar = currentChar;
		}

		// Step 5: Print the result - character with the maximum contiguous occurrence
		System.out.println(
				"Character '" + maxChar + "' has the maximum contiguous occurrence of " + maxCount + " times.");

	}
}
