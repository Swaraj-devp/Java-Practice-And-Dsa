package com.nt.Day01;

public class P08CheckBoardPattern {

	
	public static void main(String[] args) {
		
		int n =5;
		
		for (int i = 1; i <n; i++) {
			
			for (int j = 0; j <n; j++) {
				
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
