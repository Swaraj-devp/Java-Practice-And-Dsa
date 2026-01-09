package com.nt.String;

public class String09FindPermutations {
	//Find all permutations of a string.

	public static void main(String[] args) {
		
		String str = "ABC";
        System.out.println("Permutations of the string \"" + str + "\":");
        findPermutations(str, "");
	}

	private static void findPermutations(String str, String perm) {
		  if (str.isEmpty()) {
	            System.out.println(perm);
	            return;
	        }
		  
		  // Recursive case: Fix each character in the current position
	        for (int i = 0; i < str.length(); i++) {
	            // Extract the character at the current position
	            char currentChar = str.charAt(i);
	            
	            // Form the remaining string after removing the current character
	            
	            String remaining = str.substring(0, i) + str.substring(i + 1);

	            // Recursively find permutations for the remaining string
	            findPermutations(remaining, perm + currentChar);
		
	}
}
}
