package com.nt.Exercise;

import java.util.Scanner;

public class Exercise09GreteatCommanDivisor {

	public static int gcd(int a, int b) {

		while (b != 0) {
			int temp = b;
			b = a % b;// Remainder of a divided by b
			a = temp; // Update a to the previous value of b
		}
		return a;
		
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a First Number");
		int a =sc.nextInt();
		
		System.out.println("Enter a Second Number");
		int b =sc.nextInt();
		
		int result=gcd(a, b);
		
		System.out.println("The Greatest Common Divisor (GCD) of " + a + " and " + b + " is: " + result);
	
		
	}
}
