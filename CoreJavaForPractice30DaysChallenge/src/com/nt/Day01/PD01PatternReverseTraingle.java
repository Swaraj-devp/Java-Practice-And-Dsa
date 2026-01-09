package com.nt.Day01;

public class PD01PatternReverseTraingle {

	
	public static void main(String[] args) {
		
		int n=5;
		
		for (int i = 0; i <=n; i++) {
			
			for (int j = n; j >i; j--) {
				
				System.out.print("*");
			}
		
			System.out.println();
		}
	}
}

//		*****
//		****
//		***
//		**
//		*
//		
