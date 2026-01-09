package com.nt.array03;

public class String11Lowercase {

	// Convert All Strings in an Array to LowerCase
	
	public static void main(String[] args) {
		 String[] words = {"HELLO", "WORLD", "JAVA"};

	        for (int i = 0; i < words.length; i++) {
	            words[i] = words[i].toLowerCase();
	        }

	        System.out.println("Array in lowercase:");
	        for (String word : words) {
	            System.out.print(word + " ");
	        }
	    }
}
