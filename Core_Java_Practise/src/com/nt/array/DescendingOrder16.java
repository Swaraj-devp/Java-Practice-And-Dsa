package com.nt.array;

import java.util.Arrays;
import java.util.Collections;

public class DescendingOrder16 {
//Sort an Array in Descending Order
	
	public static void main(String[] args) {
		Integer[]arr= {30, 10, 50, 20, 40};
		
		 Arrays.sort(arr, Collections.reverseOrder());

	        System.out.println("Array in descending order: " + Arrays.toString(arr));
	    }
	}

