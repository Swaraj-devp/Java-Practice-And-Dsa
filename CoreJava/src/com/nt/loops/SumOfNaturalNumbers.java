package com.nt.loops;

import java.util.Scanner;

public class SumOfNaturalNumbers {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter number here");
		int n = sc.nextInt();
		int sum = 0;

		for (int i = 0; i <= n; i++) {
			sum = sum + i;
			
		}
		System.out.println("summation of first "+n +" natural numbers " +sum);
	}
}
