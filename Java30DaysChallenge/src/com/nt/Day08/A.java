package com.nt.Day08;

public class A {

	public static void main(String[] args) {
		
		String sentence = "love programming in java";
		
		String  [] words = sentence.split(" ");
		String longest = words[0];
		
		
		for (String word : words) {
			
			if (word.length()<longest.length()) {
				
				longest = word;
				
			}
			
			
		}
		
		System.out.println(longest);
	}
}
