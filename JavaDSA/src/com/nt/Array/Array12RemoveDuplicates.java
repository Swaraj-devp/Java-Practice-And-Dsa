package com.nt.Array;

import java.util.Arrays;

public class Array12RemoveDuplicates {

	
	public static void main(String[] args) {
		
		
		int []  arr = {1,2,3,4,5,7,6,5,4,3,2,1};
		
		
		Arrays.sort(arr);
		
		int unique=0;
		for (int i = 0; i < arr.length-1; i++) {
			
			
			if (arr[i] !=arr[i+1]) {
				arr[unique++] = arr[i];//store unique element and increment j
				
			}
		}
		
		arr[unique++] =arr[arr.length-1]; // Add the last element of the sorted array (always unique).
		
		System.out.print("[");
		for (int i = 0; i <unique; i++) {// Print unique elements from index 0 to unique-1.
		
			System.out.print(arr[i] +" ");
		}
		
		System.out.print("]");
	}
}
