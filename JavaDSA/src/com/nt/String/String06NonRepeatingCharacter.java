package com.nt.String;

public class String06NonRepeatingCharacter {

	//Find the first non-repeating character in a string.

	public static void main(String[] args) {
	
		String str ="sdwiss";
		
		char result =firstNonRepeatingCharacrter(str);
		System.out.println("The first non-repeating character is: " + result);
	     
	}

	private static char firstNonRepeatingCharacrter(String str) {
		
		if(str.isEmpty()) {
			
			System.out.println("String cannot be null or empty");
		}
		// Step 1: Create an array to store character counts
		int []charCount= new int[256];
		
		// Step 2: Count the occurrences of each character
		for (int i = 0; i < str.length(); i++) {
			
			charCount[str.charAt(i)]++;
			
		}

		// Step 3: Find the first character with a count of 1
		for (int i = 0; i < str.length(); i++) {
			
			
			if (charCount[str.charAt(i)]==1) {
				
				return str.charAt(i);
			}
		}
		return 0;
		
			
	}
}
