package com.nt.array03;

import java.util.Arrays;

public class String05Sorting {

	//Sort a String Array Alphabetically
	
	public static void main(String[] args) {
		
		  String[] fruits = {"orange", "apple", "banana", "grape", "kiwi"};
	        Arrays.sort(fruits);

	        System.out.println("Sorted array in ascending order:");
	        for (String fruit : fruits) {
	            System.out.print(fruit + " ");
	        }
	    }
}


