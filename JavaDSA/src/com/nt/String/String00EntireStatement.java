package com.nt.String;

import java.util.Scanner;

public class String00EntireStatement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a statement here");
		
		String statement = sc.nextLine();
		
		
		String[] words =statement.split(" ");
		
		StringBuilder reversedStatement =new StringBuilder();
		
		for (int i = words.length-1; i >=0; i--) {
			
			reversedStatement.append(words[i]);
			
			if (i!=0) {
				
				reversedStatement.append(" ");
			}
		}
		
		System.out.println("Reversed statement");
		
		System.out.println(reversedStatement.toString());
	}
	
}
