package com.nt.array03;

public class String17ReplaceSpecificString {

	//Replace a Specific String with Another String in an Array
	
	
	public static void main(String[] args) {
		
		 String[] array = {"apple", "banana", "grape"};
	        String toReplace = "banana";
	        String replacement = "orange";

	        for (int i = 0; i < array.length; i++) {
	            if (array[i].equals(toReplace)) {
	                array[i] = replacement;
	            }
	        }

	        System.out.println("Array after replacement:");
	        for (String fruit : array) {
	            System.out.print(fruit + " ");
	        }
	}
}
