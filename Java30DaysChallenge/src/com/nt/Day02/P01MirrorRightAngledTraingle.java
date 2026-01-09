package com.nt.Day02;

public class P01MirrorRightAngledTraingle {

	
	public static void main(String[] args) {
		
		int n = 5;
		
		
		for (int i = 1; i <= n; i++) {
			
			for (int j = i; j <n; j++) { //loop for spaces
				
				System.out.print(" ");
			}
			
			for (int k = 1; k <=i; k++) {
				
				System.out.print("*");
			}
			
			System.out.println();
		}
	}
}
