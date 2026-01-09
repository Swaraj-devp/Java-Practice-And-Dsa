package com.nt.FunctionsMethods;

import java.util.Scanner;

public class Demo04ReturnTheProduct {

	public static int product(int a,int b) {
		
		return a*b;
		
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A First Number");
		int a =sc.nextInt();
		
		System.out.println("Enter A Second Number");
		int b =sc.nextInt();
		
		System.out.println("Product of two Numbers"+ " "+product(a, b));
		
	}
}
