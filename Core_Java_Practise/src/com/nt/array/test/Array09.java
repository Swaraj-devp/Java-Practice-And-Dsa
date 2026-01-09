package com.nt.array.test;

import java.util.Arrays;
import java.util.Collections;

public class Array09 {

	//write a program to sort an array of integers in descending order
	
	public static void main(String[] args) {
		
		Integer[]arr= {1,2,3,4,5,6,7,8,9,10,11,1,2,3,4,5};
		
		Arrays.sort(arr,Collections.reverseOrder());
		
		System.out.println(Arrays.toString(arr));
	}
}
