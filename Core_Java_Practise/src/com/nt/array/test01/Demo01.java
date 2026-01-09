package com.nt.array.test01;

public class Demo01 {

	//write a program to find largest element in an array
	
	public static void main(String[] args) {
		
		int []arr = {1,2,3,4,5,6,7,8,9,10};
		int max=arr[0];
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]>max) {
				
				max=arr[i];
			}
		}
		
		System.out.println("laragest element in array:"+max);
	}
}
