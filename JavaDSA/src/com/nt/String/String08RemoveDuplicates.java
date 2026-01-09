package com.nt.String;

public class String08RemoveDuplicates {

	//Remove all duplicates from a string.

	public static void main(String[] args) {
		
		String str ="Programming";
		
		String result =removeDuplicates(str);
		
		System.out.println("String after remove duplicates: " +result);
	}

	private static String removeDuplicates(String str) {
		
		if (str==null||str.isEmpty()) {
			
			System.out.println("String is null");
			return str;
		}
		  // Step 1: Create a boolean array to track seen characters
		boolean[] seen = new boolean[256];// Assuming ASCII character set
		
		StringBuilder result = new StringBuilder();
		   // Step 2: Iterate through the string
		for (int i = 0; i < str.length(); i++) {
			
			char currentChar = str.charAt(i);
			
			if (!seen[currentChar]) {
				
				result.append(currentChar); // Add to result if not seen before
				
				seen[currentChar] = true;// Mark character as seen
			}
		}
		return result.toString();
	}
}
