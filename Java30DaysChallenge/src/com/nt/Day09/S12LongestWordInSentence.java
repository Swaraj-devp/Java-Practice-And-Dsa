package com.nt.Day09;

public class S12LongestWordInSentence {

	
	public static void main(String[] args) {
		
		String str = "I Love Programming in java " ;
		
		String [ ] words = str.split(" ");
		
		String longest ="";
		
		for (String word : words) {
			
			if (word.length() >longest.length()) {
				
				longest =word ;
			}
		}
		
		System.out.println("Longest Word : " +longest);
	}
}
