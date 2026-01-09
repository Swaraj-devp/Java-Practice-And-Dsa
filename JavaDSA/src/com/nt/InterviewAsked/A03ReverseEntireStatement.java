package com.nt.InterviewAsked;

import java.util.Scanner;

public class A03ReverseEntireStatement {

	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String here ");
		
		
		String str = sc.nextLine();
		
		
		String[] words = str.split(" ");
		
		String reversedStatement =" ";
		for (int i = words.length-1; i>=0; i--) {
			
			reversedStatement +=words[i]+" ";
		
		}
		
		System.out.println(reversedStatement);
	}
}
