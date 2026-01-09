package com.nt.array02;

public class A04AverageEvenNumbers {

	//Find the Average of Even Numbers in an Array
	public static void main(String[] args) {
		 int[] numbers = {2, 4, 7, 8, 10};
	        int sum = 0, count = 0;

	        for (int number : numbers) {
	            if (number % 2 == 0) {
	                sum += number;
	                count++;
	            }
	        }

	        double average = (count != 0) ? (double) sum / count : 0;
	        System.out.println("Average of even numbers: " + average);
	   
	}
}
