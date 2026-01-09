package com.nt.Day01;

public class D01FindSum {

	
	public static void main(String[] args) {
		
		int [] arr = {45,67,89,54,62,32,14,56,78,85};
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			
			sum +=arr[i];
			
		}
		
		System.out.println("Sum Of Array Is :" +sum);
	}
}
