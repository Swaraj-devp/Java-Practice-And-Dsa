package com.nt.Exercise;

import java.util.Scanner;

public class Exercise04CircumferneceOFCircle {

	public static double  calculateCircumference(double radius) {
		
		return 2*Math.PI*radius;
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Radius Here");
		double radius=sc.nextDouble();
		
		double cirecumfernce =calculateCircumference(radius);
		
		System.out.println("the circumfernce of circle is "+cirecumfernce);
		
	}
}
