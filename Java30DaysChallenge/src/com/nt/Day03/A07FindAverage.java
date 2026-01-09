package com.nt.Day03;

public class A07FindAverage {

	
	public static void main(String[] args) {
		
		int []  arr = {1,2,3,4,5,6,7};
		
		double average ;
		
		int sum =0;
		
		for (int num : arr) {
			
			sum +=num;
		}
		
		average = (double) sum / arr.length;
		
		System.out.println("Average of elements: " + average);
	}
	
}
