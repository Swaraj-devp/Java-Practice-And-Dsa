package com.nt.array02;

public class A05FindMaxMinSumExc {

	//Find the Maximum and Minimum Sum by Excluding One Element from the Array
	
	public static void main(String[] args) {
		 int[] numbers = {1, 2, 3, 4, 5};
	        int totalSum = 0;

	        for (int number : numbers) {
	            totalSum += number;
	        }

	        int maxSum = totalSum - numbers[0];
	        int minSum = totalSum - numbers[0];

	        for (int i = 1; i < numbers.length; i++) {
	            int currentSum = totalSum - numbers[i];
	            if (currentSum > maxSum) {
	                maxSum = currentSum;
	            }
	            if (currentSum < minSum) {
	                minSum = currentSum;
	            }
	        }

	        System.out.println("Maximum sum (excluding one element): " + maxSum);
	        System.out.println("Minimum sum (excluding one element): " + minSum);
	    
	}
}
