package com.nt.array03;

public class String10Uppercase {

	//Convert All Strings in an Array to Uppercase
	
	
	public static void main(String[] args) {
		
		  String[] words = {"hello", "world", "java"};

	        for (int i = 0; i < words.length; i++) {
	            words[i] = words[i].toUpperCase();
	        }

	        System.out.println("Array in uppercase:");
	        for (String word : words) {
	            System.out.print(word + " ");
	        }
	}
}
