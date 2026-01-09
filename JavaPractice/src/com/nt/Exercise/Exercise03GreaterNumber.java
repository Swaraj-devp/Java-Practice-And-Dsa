package com.nt.Exercise;

import java.util.Scanner;

public class Exercise03GreaterNumber {

	public static int greaterNumber(int a ,int b) {
		
		
		
		if (a>b) {
			
			//System.out.println("greater number is " +a);
			
			return a;
		}else {
			
			//System.out.println("greater number is " +b);
			return b;
		}
		
		//return 0;
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a First Number");
		int a =sc.nextInt();
		
		System.out.println("Enter a Second Number");
		int b =sc.nextInt();
		
		int greater =greaterNumber(a, b);
		
		System.out.println("greate number is "+greater);
	}
}
