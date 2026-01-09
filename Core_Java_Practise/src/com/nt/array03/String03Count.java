package com.nt.array03;

public class String03Count {
//Write a program to count how many times a specific string appears in an array.
	
	public static void main(String[] args) {
		
		 String[] fruits = {"apple", "banana", "apple", "orange", "apple"};
		 
		 String target = "apple";
	        int count = 0;

	        for (String fruit : fruits) {
	            if (fruit.equals(target)) {
	                count++;
	            }
	        }

	        System.out.println(target + " appears " + count + " times in the array.");
	    }
}
