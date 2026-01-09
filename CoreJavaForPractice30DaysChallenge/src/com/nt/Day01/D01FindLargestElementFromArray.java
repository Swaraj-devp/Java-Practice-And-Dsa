package com.nt.Day01;

public class D01FindLargestElementFromArray {

	
	public static void main(String[] args) {
		
		int [] arr = {1,3,4,5,6,7,4,7,8,9,21,23,21};
		
		int max=0;
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]>max) {
				
				max =arr[i];
			}
			
		}
		
		System.out.println(max);
	}
}
