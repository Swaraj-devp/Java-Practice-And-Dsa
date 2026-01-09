package com.nt.DSA;

import java.util.Scanner;

public class DSA01ReverseString {

	// Write a Java program to reverse a given string without using any built-in
	// functions.

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		 System.out.println("Enter Your name");
		String name = sc.next();

		// Reverse String

		StringBuilder sb = new StringBuilder(name);

		for (int i = 0; i < sb.length() / 2; i++) {
               
			int front = i;
			int back = sb.length() - 1 - i;

			char frontChar = sb.charAt(front);
			char backChar = sb.charAt(back);

			sb.setCharAt(front, backChar);
			sb.setCharAt(back, frontChar);

		}

		System.out.println(sb);
	}

}
