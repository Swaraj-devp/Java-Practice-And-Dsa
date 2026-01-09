package com.nt.array02;

public class A07LeftRotateArray {

	//Left Rotate an Array by One Position
	
	
	public static void main(String[] args) {
		int[]numbers= {2,3,4,5,6,7,8};
		
		int first=numbers[0];
		
			for (int i = 0; i < numbers.length-1; i++) {
				 numbers[i] = numbers[i + 1];
		    }
		    	numbers[numbers.length - 1] = first;
		
		    		System.out.println("Array after left rotation:");
			    for (int num : numbers) {
			        System.out.print(num + " ");
			    }
	}
}
