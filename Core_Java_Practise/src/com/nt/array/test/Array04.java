package com.nt.array.test;

public class Array04 {

	//write a program to calculate average of element in an array
	
	public static void main(String[] args) {
		
		int[]arr= {1,2,3,4,5,6,7,8,9,10};
		
		int sum=arr[0];
		
		for (int num : arr) {
			
			sum +=num;
		}
		
		
		double average=(double) sum/arr.length;
		
		System.out.println("Array Average: "+average);
	}
}
