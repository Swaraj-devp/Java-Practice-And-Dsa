package com.nt.Pattern02;

public class A14PrintStarsWithNumberRows {

	
	public static void main(String[] args) {
		
		int n=5;
		
		
		for (int i = 1; i <=n; i++) {
			
			System.out.print(i);
			for (int j = 1; j <i; j++) {
				
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
}


//			1
//			2*
//			3**
//			4***
//			5****
