package com.nt.array03;

import java.util.Arrays;

public class String13LastString {

	//Find the Last String Alphabetically
	
	
	public static void main(String[] args) {
		
		String[] words = {"banana","mango", "apple", "kiwi", "grape", ""};
        Arrays.sort(words);

        System.out.println("Last string alphabetically: " + words[words.length - 1]);
    
	}
}
