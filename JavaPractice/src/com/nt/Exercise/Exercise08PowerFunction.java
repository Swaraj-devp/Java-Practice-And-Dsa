package com.nt.Exercise;

import java.util.Scanner;

public class Exercise08PowerFunction {

	public static double power (double x,int n) {
		
		double result =1;
		 for (int i = 0; i < Math.abs(n); i++) {
	            result *= x;
	        }
	        
	        // Handle negative powers
	        if (n < 0) {
	            result = 1 / result;
	        }
	        
	        return result;
	    
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		 System.out.print("Enter the base number (x): ");
	        double x = sc.nextDouble();
	        
	        System.out.print("Enter the exponent (n): ");
	        int n = sc.nextInt();
	        
	        
	        double result = power(x, n);
	        
	        System.out.println(x + " raised to the power of " + n + " is: " + result);
	}
}
