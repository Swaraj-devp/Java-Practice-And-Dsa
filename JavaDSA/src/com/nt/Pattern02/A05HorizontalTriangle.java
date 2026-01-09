package com.nt.Pattern02;

public class A05HorizontalTriangle {

	
	public static void main(String[] args) {
		
		int n=5;
		
		for (int i = 1; i <=n; i++) {
			
			
			for (int j = 0; j <i; j++) {
				
				System.out.print("*");
			}
			System.out.println();
		}
		
		//half
		
		for (int k = 1; k <n; k++) {
			
			for (int j = n-1; j >=k ;j--) {
				
				System.out.print("*");
			}
			
			System.out.println();
		}
	}
}
