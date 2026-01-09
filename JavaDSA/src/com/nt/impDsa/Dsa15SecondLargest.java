package com.nt.impDsa;

public class Dsa15SecondLargest {

//	 Find Second Largest Element
//	 Write a Java program to find the second largest element in an array.

	
	public static void main(String[] args) {
		
		
		int [] arr = {1,2,3,4,5,6};
		
		int max =0,secondMax =0;
		
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]>max) {
				
				secondMax =max;
				max =arr[i];
			}else if (arr[i]>secondMax &&arr[i]!=max) {
				
				secondMax =arr[i];
			} 
		}
			System.out.println(secondMax);
		
	}
}
