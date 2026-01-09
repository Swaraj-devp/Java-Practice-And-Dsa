package com.nt.ArrayPractice;

public class Arr02SecondSmallest {

	public static void main(String[] args) {
		
		
		int [] arr = {3,2,3,43,5536,3543,312,2314,312,4};
		
		
		int min =Integer.MAX_VALUE ,secondMin =Integer.MAX_VALUE;
		
		
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]<min) {
				
			  secondMin =min;
			  
			  min =arr[i];
			}else if(arr[i]<secondMin && arr[i]!=min) {
				
				secondMin =arr[i];
			}
		}
		
		System.out.println(secondMin);
	}
}
