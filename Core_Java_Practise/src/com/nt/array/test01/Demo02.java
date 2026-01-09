package com.nt.array.test01;

public class Demo02 {

	//write a program to find smallest element in array
	
	public static void main(String[] args) {
		
		int []arr= {1,2,3,4,5,6,7,8,8,9};
		
		int min= arr[0];
		
		
		for(int i =0;i <arr.length;i++) {
			
			if(arr[i]<min) {
				
				min=arr[i];
				
			}
		}
		
		System.out.println("smallest elment in array: "+ min);
	}
}
