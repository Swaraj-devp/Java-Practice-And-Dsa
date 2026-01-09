package com.nt.FunctionsMethods;

import java.util.Scanner;

public class Demo05Factorial {

	public static void  factorial(int num) {
		if (num<0) {
			System.out.println("please enter number greater than or equal to 0");
		}else {
		int factorial=1;
		for (int i =num; i>=1; i--) {
			factorial =factorial*i;
		}
		
		System.out.println(factorial);
		
		
	}
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A  Number");
		int num =sc.nextInt();
		
		factorial(num);
		
		
	}
}
