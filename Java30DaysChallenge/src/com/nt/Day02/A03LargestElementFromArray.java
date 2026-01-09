package com.nt.Day02;

public class A03LargestElementFromArray {

	public static void main(String[] args) {
		

		int [ ]  arr = {1,2,3,4,5,57,};
		
		
		int min = Integer.MAX_VALUE ,SecondMin = Integer.MAX_VALUE;
		
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]<min) {
				
				SecondMin = min;
				min = arr[i];
				
			}else if (arr[i]<SecondMin &&arr[i]!=min) {
				
				SecondMin =arr[i];
			}
		}
		
		System.out.println("Second Smallest Elemeent From array : " +SecondMin);
	}
	
	
}
