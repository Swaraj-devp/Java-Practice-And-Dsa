package com.nt.array03;

public class String02ShortestString {

	//Find the Shortest String in an Array
	
	public static void main(String[] args) {
		 String[] words = {"apple", "banana", "strawberry", "kiwi", "pineapple"};
		 
		 String shortest=words[0];
		 
		 for (String word : words) {
			
			 if (word.length()<shortest.length()) {
				
				 shortest=word;
			}
		}
	}
}
