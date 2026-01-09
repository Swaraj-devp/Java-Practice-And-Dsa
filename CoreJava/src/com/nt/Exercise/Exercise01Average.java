package com.nt.Exercise;

import java.util.Scanner;

public class Exercise01Average {

	  public static int findaverage(int a, int b,int c) {
		  int sum=a+b+c;
		  int Average = sum/3;
		  return Average;
	  }
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter A First Number");
		int a =sc.nextInt();
		System.out.println("Enter A Second Number");
		int b =sc.nextInt();
		System.out.println("Enter A Third Number");
		int c =sc.nextInt();
		
		System.out.println("Average is "+ findaverage(a, b, c));
	}
}
