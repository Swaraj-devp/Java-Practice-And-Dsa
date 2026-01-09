package com.nt.pattern;

public class Pattern08 {

	public static void main(String[] args) {
		
		int n=6;
		for (int i = 1; i <=n; i++) {
			
			for (int j = n; j >=i; j--) {
				
				System.out.print(" ");
			}
			
			for (int k = 1; k <(i*2); k++) {
				
				System.out.print("*");
			}
			
			/*
			 * for (int l = 2; l <=i; l++) {
			 * 
			 * System.out.print("*"); }
			 */
			
			System.out.println();
		}
		
	}
}
