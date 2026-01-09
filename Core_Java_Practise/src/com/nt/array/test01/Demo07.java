package com.nt.array.test01;

public class Demo07 {

	//write a program to find second largest element in array
	
	public static void main(String[] args) {
		
		int []arr= {1,2,3,4,5,6,7,8,9,10};
		
		int max=Integer.MIN_VALUE,secondmax=Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]>max) {
				
				secondmax=max;
				max=arr[i];
			}
			else if(arr[i]>secondmax&&arr[i]!=max);
		}
		
		System.out.println(secondmax);
	}
}
