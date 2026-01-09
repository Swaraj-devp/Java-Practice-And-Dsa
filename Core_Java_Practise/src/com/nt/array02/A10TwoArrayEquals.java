package com.nt.array02;

import java.util.Arrays;

public class A10TwoArrayEquals {

	//Check if Two Arrays are Equal
	
	public static void main(String[] args) {
		 int[] array1 = {1, 2, 3, 4, 5};
	        int[] array2 = {1, 2, 3, 4, 5};

	        if (Arrays.equals(array1, array2)) {
	            System.out.println("Both arrays are equal.");
	        } else {
	            System.out.println("Arrays are not equal.");
	        }
	    }
	}