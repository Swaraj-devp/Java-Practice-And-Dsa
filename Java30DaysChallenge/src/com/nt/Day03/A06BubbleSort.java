package com.nt.Day03;

public class A06BubbleSort {

	
	public static void main(String[] args) {
		
		
		int []  arr = {1,3,5,6,8,7,13,15};
		
		int temp;
		
		
		for (int i = 1; i < arr.length-1; i++) {
			
			
			for (int j = 0; j < arr.length-i-1; j++) {
				
				if (arr[j]>arr[j+1]) {
					
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
				
			}
		}
		
		System.out.print("Sorted Arrays : ");
		
		for (int num : arr) {
			
			System.out.print(num+" ");
		}
	}
}
