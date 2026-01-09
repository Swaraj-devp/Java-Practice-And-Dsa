package com.nt.Array;

public class Array04Sum {

	/*
	 * 4. Find the sum of all elements in an array. Input: [1, 2, 3, 4, 5] Output:
	 * 15
	 */
	
	public static void main(String[] args) {
		
		int []arr = {1,2,3,4,5,6,7,8,9,10};
		int sum =0;
		for (int i : arr) {
			
			sum +=i;
		}
		System.out.println("Sum of all elements: "+sum);
	}
}
