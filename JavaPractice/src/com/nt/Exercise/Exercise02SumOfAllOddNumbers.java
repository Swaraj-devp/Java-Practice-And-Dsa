package com.nt.Exercise;

import java.util.Scanner;

public class Exercise02SumOfAllOddNumbers {

	public static int sumofOddNumber(int num) {
		int sum =0;
		
		for (int i = 1; i <=num; i++) {
			 if (i % 2 != 0) { // Check if 'i' is odd
		            sum += i;
		        }
		}
		return sum;
		
	}
	public static void main(String[] args) {
		
		Scanner  sc = new Scanner(System.in);
		
		System.out.println("Enter A Number");
		int num =sc.nextInt();
		
		int sum =sumofOddNumber(num);
		
		System.out.println("The sum of all odd numbers from 1 to "+ num +" is " +sum);
	}
}
