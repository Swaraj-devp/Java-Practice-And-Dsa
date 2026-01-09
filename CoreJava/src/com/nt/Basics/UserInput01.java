package com.nt.Basics;

import java.util.Scanner;

public class UserInput01 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number");
		int a = sc.nextInt();
		
		System.out.println("enter second number ");
		int b =sc.nextInt();
		
		int sum =a+b;
		
		System.out.println(" summation is :"+sum);
	}
}
