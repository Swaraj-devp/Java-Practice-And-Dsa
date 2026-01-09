package com.nt.Array;

import java.util.Arrays;

public class Array09MergeArray {

	/*
	 * Merge two sorted arrays. Input: [1, 3, 5] and [2, 4, 6] Output: [1, 2, 3, 4,
	 * 5, 6]
	 */
	
	public static void main(String[] args) {
		
		
		int [] arr1= {1,3,5};
		
		int [] arr2 = {2,4,6};
		
		int [] arr3 = new int[arr1.length +arr2.length];
		
		
		for (int i = 0; i < arr1.length; i++) {
			
			arr3[i] =arr1[i];
		}
		
		for (int i = 0; i < arr2.length; i++) {
			
			arr3[i+arr1.length] =arr2[i];
		}
		
		Arrays.sort(arr3);
		System.out.println(Arrays.toString(arr3));
	}
}
