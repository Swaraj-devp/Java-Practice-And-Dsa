package com.nt.impDsa;

public class Dsa09Sum {

	/*
	 * 9. Sum of Digits Write a Java function to find the sum of digits of a number.
	 */

	public static void main(String[] args) {

		int num = 12345; // Example number

		// Call the function and display the sum of digits
		int result = sumOfDigits(num);
		System.out.println("Sum of digits is " + result);
	}

	public static int sumOfDigits(int num) {
		int sum = 0;

		// Make the number positive if it's negative
		num = Math.abs(num);

		// Sum the digits
		while (num != 0) {
			sum += num % 10; // Add the last digit to sum
			num /= 10; // Remove the last digit
		}

		return sum;
	}

}