package com.nt.String;

import java.util.Scanner;

public class String05UpperCaseLowerCase {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String here");

		String str = sc.next();

		String lowercase =str.toLowerCase();

		System.out.println("Lower Case  " + lowercase);
		
		String uppercase =str.toUpperCase();
		
		
		
		System.out.println("UpperCase  " + uppercase);
	}
}
