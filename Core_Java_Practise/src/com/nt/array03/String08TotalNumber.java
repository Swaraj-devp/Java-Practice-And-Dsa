package com.nt.array03;

public class String08TotalNumber {

	//Count the Total Number of Characters in a String Array
	
	public static void main(String[] args) {
		
		 String[] words = {"hello", "world", "java"};
	        int totalCharacters = 0;

	        for (String word : words) {
	            totalCharacters += word.length();
	        }

	        System.out.println("Total number of characters: " + totalCharacters);
	    
	}
}
