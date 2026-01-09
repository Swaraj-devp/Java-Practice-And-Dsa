package com.nt.Day01;

public class D01CountOccurences {

	
	public static void main(String[] args) {
		
		int [] arr = {45,67,89,54,62,32,14,56,78,85};
		
		int count =0;
		int target =45;
		
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]==target) {
				
				count++;
			}
			
		}
		
		System.out.println("Count Occurences "+target+ " :is " + count);
	}
}
