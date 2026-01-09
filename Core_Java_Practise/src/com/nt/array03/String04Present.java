package com.nt.array03;

public class String04Present {

	// Check if a Specific String is Present in an Array
	
	public static void main(String[] args) {
		
		 String[] animals = {"dog", "cat", "elephant", "tiger", "lion"};
	        String search = "elephant";
	        boolean found = false;

	        for (String animal : animals) {
	            if (animal.equals(search)) {
	                found = true;
	                break;
	            }
	        }

	        if (found) {
	            System.out.println(search + " is found in the array.");
	        } else {
	            System.out.println(search + " is not found in the array.");
	        }
	    
	}
}
