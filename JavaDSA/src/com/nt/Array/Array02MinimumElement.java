package com.nt.Array;

public class Array02MinimumElement {

	/*
	 * Find the minimum element in an array. Input: [4, 2, 7, 1, 9] Output: 1
	 */
	
	public static void main(String[] args) {
		
		int [] arr = {4,2,7,1,9};
		
		int min =arr[0];
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]<min) {
				
				min =arr[i];
			}
		}
		
		System.out.println("Smallest element in array :" +min);
	}
}
