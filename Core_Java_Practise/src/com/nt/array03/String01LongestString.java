package com.nt.array03;

public class String01LongestString {

	//Write a program to find the longest string in an array.
	public static void main(String[] args) {
		
		 String[] words = {"apple", "banana", "strawberry", "kiwi", "pineapple"};
		 
		 String longest=words[0];
		 
		 for (String word : words) {
			
			 if (word.length()>longest.length()) {
				 longest=word;
			}
		}
		 System.out.println(longest);
	}
}
