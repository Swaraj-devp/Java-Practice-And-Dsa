package com.nt.array.test;

public class Array03 {

	//write a program to calculate sum of all elements in an array
	
	public static void main(String[] args) {
	
		int []arr= {1,2,3,4,5,6,7,8,9};
		int sum=arr[0];
		
		for (int i : arr) {
		
			sum+=i;
		}
		
		System.out.println(sum);
	}
}
