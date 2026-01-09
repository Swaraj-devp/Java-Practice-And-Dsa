package com.nt.array.test;

public class Array07 {

	//write a program to find second largest element in array
	
	
	public static void main(String[] args) {
		
		int[]arr={1,2,3,4,5,6,7,8,9};
		
		int max=Integer.MIN_VALUE,secondMax=Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]>max) {
				secondMax=max;
				max=arr[i];
			}else if(arr[i]>secondMax&&arr[i]!=max);
		}
		System.out.println(secondMax);
	}
}
