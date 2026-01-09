package com.nt.ArrayPractice;

public class Arr13InterSection {

	
	public static void main(String[] args) {
		
		
		int [] arr = {1,3,2,5,6,7};
		
		int []  arr2 = {1,2,3,5,9,8};
		
		
		
		for (int i = 0; i < arr.length; i++) {
			
			for (int j = 0; j < arr2.length; j++) {
				
				
				if (arr[i]==arr2[j]) {
					
					System.out.print(arr[i]+" ");
				}
			}
		}
	}
}
