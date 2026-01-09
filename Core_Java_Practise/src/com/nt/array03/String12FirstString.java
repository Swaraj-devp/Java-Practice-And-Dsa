package com.nt.array03;

import java.util.Arrays;

public class String12FirstString {

	//Find the First String Alphabetically
	
	
	public static void main(String[] args) {
		 String[] words = {"banana", "apple", "kiwi", "grape", "mango"};
	        Arrays.sort(words);

	        System.out.println("First string alphabetically: " + words[0]);
	    
	}
}
