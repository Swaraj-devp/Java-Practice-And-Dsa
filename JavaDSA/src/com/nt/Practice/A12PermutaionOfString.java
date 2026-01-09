package com.nt.Practice;

public class A12PermutaionOfString {

	public static void main(String[] args) {
		String str = "abc";
		System.out.println("All permutations of the string: " + str);
		findPermutations(str, "");
	}

	// Recursive method to find permutations
	private static void findPermutations(String str, String permutation) {
		// Base case: if the input string is empty, print the permutation
		if (str.isEmpty()) {
			System.out.println(permutation);
			return;
		}

		// Recursive case: iterate through each character in the string
		for (int i = 0; i < str.length(); i++) {
			// Extract the current character
			char ch = str.charAt(i);

			// Create the remaining string after removing the current character
			String remaining = str.substring(0, i) + str.substring(i + 1);

			// Recursively call the function with the remaining string and updated
			// permutation
			findPermutations(remaining, permutation + ch);
		}
	}

}
