package com.nt.Array;

public class Array07SecondLargestElement {

	/*
	 * Find the second largest element in an array. Input: [12, 35, 1, 10, 34, 1]
	 * Output: 34
	 */
	
	
	public static void main(String[] args) {
		
		int [] arr = {12,35,1,10,34,34,1};
		
		 int max = Integer.MIN_VALUE, secondMax = Integer.MIN_VALUE;
	        
		
		for (int i = 0; i < arr.length; i++) {
			
			 if (arr[i] > max) {
	                secondMax = max;
	                max = arr[i];
	            } else if (arr[i] > secondMax && arr[i] != max) {
	                secondMax = arr[i];
	            }
	        }
	        
	        System.out.println("Second largest element: " + secondMax);
	    }
}
