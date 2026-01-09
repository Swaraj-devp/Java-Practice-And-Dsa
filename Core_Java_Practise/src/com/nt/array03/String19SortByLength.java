package com.nt.array03;

import java.util.Arrays;
import java.util.Comparator;

public class String19SortByLength {

	//Sort an Array of Strings by Their Length
	
	public static void main(String[] args) {
	
		 String[] words = {"apple", "banana", "kiwi", "grape", "watermelon"};
	        Arrays.sort(words, Comparator.comparingInt(String::length));

	        System.out.println("Array sorted by length:");
	        for (String word : words) {
	            System.out.println(word);
	        }
	}
}
