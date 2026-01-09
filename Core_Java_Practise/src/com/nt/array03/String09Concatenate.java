package com.nt.array03;

public class String09Concatenate {

	// Concatenate All Strings in a String Array into One String
	
	
	public static void main(String[] args) {
		 String[] words = {"hello", "world", "java"};
	        StringBuilder concatenated = new StringBuilder();

	        for (String word : words) {
	            concatenated.append(word).append(" ");
	        }

	        System.out.println("Concatenated String: " + concatenated.toString().trim());
	    
	}
}
