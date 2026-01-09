package com.nt.FunctionsMethods;

import java.util.Scanner;

public class Demo03ReturnTheSum {

	public static int calculateSum(int a,int b) {
		int sum =a+b;
		
		return sum;
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A First Number");
		int a = sc.nextInt();
		
		System.out.println("Enter A second Number");
		int b = sc.nextInt();
		
		int sum =calculateSum(a,b);
		System.out.println(sum);
	}
}
