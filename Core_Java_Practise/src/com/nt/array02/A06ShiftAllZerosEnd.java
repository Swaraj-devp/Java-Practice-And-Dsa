package com.nt.array02;

public class A06ShiftAllZerosEnd {

	//Shift All Zeroes to End of the Array
	
	public static void main(String[] args) {
		
		 int[] numbers = {0, 1, 0, 3, 12};
	        int count = 0; 

	        for (int i = 0; i < numbers.length; i++) {
	            if (numbers[i] != 0) {
	                numbers[count++] = numbers[i];
	            }
	        }

	        while (count < numbers.length) {
	            numbers[count++] = 0;
	        }

	        System.out.println("Array after shifting zeroes:");
	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }
	    
	}
}
