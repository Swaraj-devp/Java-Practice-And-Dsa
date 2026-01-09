package com.nt.array02;

public class A08RightRotateArray {

	// Right Rotate an Array by One Position
	
	
	public static void main(String[] args) {
		 int[] numbers = {1, 2, 3, 4, 5};
	        int last = numbers[numbers.length - 1];

	        for (int i = numbers.length - 1; i > 0; i--) {
	            numbers[i] = numbers[i - 1];
	        }
	        numbers[0] = last;

	        System.out.println("Array after right rotation:");
	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }
	    
	}
}
