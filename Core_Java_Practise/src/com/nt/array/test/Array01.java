package com.nt.array.test;

public class Array01 {

	//Write a program to find largest element in array

	public static void main(String[] args) {
		
		int[]arr= {1,2,3,4,5,6,7,8,9};
		
		int max=arr[0];
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]>max) {
				  max=arr[i];
			}
		}
		
		System.out.println("largest element :"+max);
	}
	
}
