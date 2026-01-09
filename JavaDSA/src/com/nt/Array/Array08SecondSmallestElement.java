package com.nt.Array;

public class Array08SecondSmallestElement {

	public static void main(String[] args) {
		
		/*
		 * 8. Find the second smallest element in an array. Array 50 Practice Questions
		 * 2 Input: [12, 13, 11, 15, 14] Output: 12
		 */
		
		int [] arr= {12, 13, 11, 15, 14};
		
		int min = Integer.MAX_VALUE ,secondsmallest=Integer.MAX_VALUE;
		
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]<min) {
				
				secondsmallest =min;
				min=arr[i];
				
			}
			else if (arr[i] < secondsmallest && arr[i] != min) {
				
				secondsmallest =arr[i];
			}
		}
		
		System.out.println("Second smallest element from array is :" +secondsmallest);
	}
}
