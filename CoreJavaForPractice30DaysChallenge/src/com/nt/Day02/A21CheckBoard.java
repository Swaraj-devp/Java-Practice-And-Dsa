package com.nt.Day02;

public class A21CheckBoard {

	
	public static void main(String[] args) {
		
		int n=4;
		
		
		for (int i = 1; i <=n; i++) {
			
			for (int j = 1; j <=n; j++) {
				
				if (i==2 ||i==4) {
					System.out.print(" *");
				}else {
					System.out.print("* ");
				}
				
			}
		
		
		System.out.println();
		}
	}
}
