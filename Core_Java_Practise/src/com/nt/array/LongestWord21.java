package com.nt.array;

public class LongestWord21 {

	//Find the Longest Word in a String
	
	
	public static void main(String[] args) {
		  String str = "Find the longest word in this sentence";
	        String[] words = str.split(" ");
	        String longestWord = "";

	        for (String word : words) {
	            if (word.length() > longestWord.length()) {
	                longestWord = word;
	            }
	        }

	        System.out.println("The longest word is: " + longestWord);
	    
	}
}
