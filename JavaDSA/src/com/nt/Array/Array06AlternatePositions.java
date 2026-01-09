package com.nt.Array;

public class Array06AlternatePositions {

	/*
	 * 6. Print the elements of an array in alternate positions. Input: [1, 2, 3, 4,
	 * 5, 6] Output: [1, 3, 5]
	 */
	
	public static void main(String[] args) {
		
		int [] arr= {1,2,3,4,5,6};
		
		System.out.print("Alternate Positions : [");
		
		for (int i = 0; i < arr.length; i+=2) {
			
			System.out.print(arr[i]);
			
			 if (i + 2 < arr.length) { // Add a comma for all except the last element
	                System.out.print(", ");
	            }
		}
		  System.out.print("]");
	}
}
