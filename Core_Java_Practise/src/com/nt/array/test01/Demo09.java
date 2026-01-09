package com.nt.array.test01;

import java.util.Arrays;
import java.util.Collections;

public class Demo09 {

	//write a program to sort an array of integers in descending order
	
	
	public static void main(String[] args) {
		
		//by default method
		Integer[]arr= {1,2,3,4,5,6,7,8,9,10};
		
		
		Arrays.sort(arr,Collections.reverseOrder());
		
		System.out.println(Arrays.toString(arr));
		
		
		
		//using bubble sort method
		 int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9,10};

	      
	        for (int i = 0; i < arr1.length - 1; i++) {
	            for (int j = 0; j < arr1.length - 1 - i; j++) {
	                if (arr1[j] < arr1[j + 1]) {
	                  
	                    int temp = arr1[j];
	                    arr1[j] = arr1[j + 1];
	                    arr1[j + 1] = temp;
	                }
	            }
	        }
	        

	       
	        System.out.print("Array sorted in descending order: ");
	        for (int i : arr1) {
	            System.out.print(i + " ");
	        }
	}
}
