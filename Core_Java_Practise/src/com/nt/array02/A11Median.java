package com.nt.array02;

import java.util.Arrays;

public class A11Median {

	//Find the Median of an Array
	
	public static void main(String[] args) {
		int[]numbers= {3,2,4,2,5};
		
		Arrays.sort(numbers);
		
		double median;
		int n = numbers.length;
		
		
		if (n%2!=0){
			
			 median = numbers[n / 2];
		}else {
			
			 median = (numbers[(n / 2) - 1] + numbers[n / 2]) / 2.0;
		}
		 System.out.println("The median is: " + median);
	}
}
