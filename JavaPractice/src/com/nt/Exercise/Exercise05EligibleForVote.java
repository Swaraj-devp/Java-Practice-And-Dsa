package com.nt.Exercise;

import java.util.Scanner;

public class Exercise05EligibleForVote {

	public static String  eligibleForVote(int age) {
		
		if (age>=18) {
			return "Eligible For vote";
		}else {
			
			return "Not eligible for vote";
		}
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter age Is Here");
		int age =sc.nextInt();
		
		String result =eligibleForVote(age);
		
		System.out.println(result);
		
	}
}
