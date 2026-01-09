package com.nt.array03;

public class String07ReverseOrder {

	//Reverse the Order of Elements in a String Array
	
	public static void main(String[] args) {
		
		 String[] fruits = {"apple", "banana", "grape", "orange", "kiwi"};

	        System.out.println("Original Array:");
	        for (String fruit : fruits) {
	            System.out.print(fruit + " ");
	        }

	        System.out.println("\nReversed Array:");
	        for (int i = fruits.length - 1; i >= 0; i--) {
	            System.out.print(fruits[i] + " ");
	        }
	}
}
