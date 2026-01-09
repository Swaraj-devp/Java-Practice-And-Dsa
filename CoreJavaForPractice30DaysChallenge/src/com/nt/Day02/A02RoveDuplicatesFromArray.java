package com.nt.Day02;

import java.util.Arrays;

public class A02RoveDuplicatesFromArray {

	
	public static void main(String[] args) {
		
		int [] arr = {1,2,3,4,5,6,7,8,9,8,7,6,5,4,4};
		
		Arrays.sort(arr);
		
		int unique=0;
		for (int i = 0; i < arr.length-1; i++) {
			
		
		if (arr[i]!=arr[i+1]) {
			
			arr[unique++]=arr[i];
		}
		
		
		}
		
		arr[unique++] =arr[arr.length-1];
		
	
	System.out.print("[");
	for (int i = 0; i <unique; i++) {// Print unique elements from index 0 to unique-1.
	
		System.out.print(arr[i] +" ");
	}
	
	System.out.print("]");

	}

}
