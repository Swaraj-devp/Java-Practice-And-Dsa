package com.nt.array;

public class LargestElement01 {

	
	//Write a program to find the largest element in an array.
	
	public static void main(String[] args) {
		
		int[]arr = {1,2,14,51,52,56,58,98,89,78};
		
		
		int max=arr[0];
		
		for (int i = 0; i < arr.length; i++) {
			
			if(arr[i]>max) {
				
				max=arr[i];
				
			}
		}
		
		System.out.println(max);
	}
}
