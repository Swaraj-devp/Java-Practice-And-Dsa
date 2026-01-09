package com.nt.conditonalStatements;

import java.util.Scanner;

public class ConditionalStatements03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter first number");
		int num1 =sc.nextInt();
		
		System.out.println("enter second number");
		int num2 =sc.nextInt();
		
		
		if (num1 ==num2) {
			
			System.out.println("both numbers are equals");
		}
		else {
			
			if (num1>num2) {
				
				System.out.println("number1 is greater than number2");
			}else {
				
				System.out.println("number2 is not greater than number2");
			}
		}
	}
}
