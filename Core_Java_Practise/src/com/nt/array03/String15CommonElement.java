package com.nt.array03;

import java.util.HashSet;

public class String15CommonElement {

	// Find the Common Elements Between Two String Arrays
	
	
	public static void main(String[] args) {
		
		 String[] array1 = {"apple", "banana", "kiwi"};
	        String[] array2 = {"banana", "kiwi", "grape"};

	        HashSet<String> set = new HashSet<>();
	        for (String s : array1) {
	            set.add(s);
	        }

	        System.out.println("Common elements:");
	        for (String s : array2) {
	            if (set.contains(s)) {
	                System.out.println(s);
	            }
	        }
	}
}
