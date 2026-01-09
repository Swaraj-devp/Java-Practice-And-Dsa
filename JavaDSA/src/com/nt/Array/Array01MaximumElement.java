package com.nt.Array;

public class Array01MaximumElement {

	/*
	 * 1. Find the maximum element in an array. Input: [1, 2, 3, 4, 5] Output: 5
	 */
	
	
	public static void main(String[] args) {
		
		
		
		int []arr = {1,2,3,4,5};
		
		int max =0;
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]>max) {
				
				max =arr[i];
			}
			
			
		}
		System.out.println("maximum element in an array is : "+max);
	}
	
	
	
}
