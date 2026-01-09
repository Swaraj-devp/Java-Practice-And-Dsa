package com.nt.Pattern01;

public class Pattern08FloydTraingle {

	public static void main(String[] args) {
		
//		1 
//		2 3 
//		4 5 6 
//		7 8 9 10 
//		11 12 13 14 15 

		int n = 5;

		int number = 1;
		// outer Loop
		for (int i = 1; i <= n; i++) {

			// inner Loop
			for (int j = 1; j <= i; j++) {
				System.out.print(number + " ");
				number++;// number =number+1
			}
			System.out.println();
		}

	}
}
