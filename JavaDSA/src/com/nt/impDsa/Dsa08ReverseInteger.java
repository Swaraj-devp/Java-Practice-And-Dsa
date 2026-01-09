package com.nt.impDsa;

import java.util.Scanner;

public class Dsa08ReverseInteger {

//	8. Reverse an Integer
//	Write a Java program to reverse the digits of a given integer.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input the integer
		System.out.print("Enter an integer: ");
		int num = sc.nextInt();

		// Reverse the integer and display the result
		int result = reverseInteger(num);
		System.out.println("The reversed number is: " + result);

		sc.close(); // Close scanner

	}

	private static int reverseInteger(int num) {
		int reversed = 0;

		// Iterate through each digit
		while (num != 0) {
			int digit = num % 10; // Get the last digit
			reversed = reversed * 10 + digit; // Append the digit to the reversed number
			num /= 10; // Remove the last digit from the original number
		}

		return reversed;
	}

}
