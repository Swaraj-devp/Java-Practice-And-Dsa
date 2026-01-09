package com.nt.array;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates08 {

	// Remove duplicates from an array
	
	
	
	public static void main(String[] args) {
		
		 int[] arr = {2, 8, 1,8,7, 7, 5, 2, 8};
	        Set<Integer> uniqueSet = new HashSet<>();
	        
	        for (int number : arr) {
	        	uniqueSet.add(number);
	        }

	        System.out.println("Array without duplicates: " + uniqueSet);
	    }
	}