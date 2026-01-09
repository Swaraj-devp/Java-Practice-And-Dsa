package com.nt.Day01;

public class SD01FindFirstNonRepeatingCharacter {

	    public static char findFirstNonRepeatingChar(String str) {
	        int[] charCount = new int[256]; // Array to store character frequencies (ASCII size)

	        // First pass: Count occurrences of each character
	        for (int i = 0; i < str.length(); i++) {
	            charCount[str.charAt(i)]++;
	        }

	        // Second pass: Find the first character with count 1
	        for (int i = 0; i < str.length(); i++) {
	            if (charCount[str.charAt(i)] == 1) {
	                return str.charAt(i);
	            }
	        }

	        // Return a special character if no non-repeating character exists
	        return '\0'; // Null character indicates no result
	    }

	    public static void main(String[] args) {
	        String input = "swiss";
	        char result = findFirstNonRepeatingChar(input);

	        if (result != '\0') {
	            System.out.println("The first non-repeating character is: " + result);
	        } else {
	            System.out.println("No non-repeating character found.");
	        }
	    }
	}
