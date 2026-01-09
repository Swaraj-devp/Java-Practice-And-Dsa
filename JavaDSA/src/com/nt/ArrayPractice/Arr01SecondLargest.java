package com.nt.ArrayPractice;

public class Arr01SecondLargest {

	
	public static void main(String[] args) {
		
		int [] arr = {14,2,3,4,5,6,8,8,9,1,12,12};
		
		int max =Integer.MIN_VALUE ,SecondMax =Integer.MIN_VALUE;
		
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]>max) {
				
				SecondMax =max;
				
				max =arr[i];
			}else if(arr[i]>SecondMax &&arr[i]!=max) {
				
				SecondMax = arr[i];
			}
			
			
		}
		
		System.out.println(SecondMax);
	}
}
