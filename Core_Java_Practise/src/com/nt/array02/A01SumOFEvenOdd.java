package com.nt.array02;

public class A01SumOFEvenOdd {

	// Find the Sum of Even and Odd Numbers in an Array
	
	
	public static void main(String[] args) {
		int numbers[]= {2,3,5,7,8,9,11,13};
		
		int sumEven =0;
		int sumOdd=0;
		
		for (int i : numbers) {
			
			if (i%2==0) {
				sumEven+=i;
			}else {
				sumOdd+=i;
			}
		}
		System.out.println("sum of even numbers"+sumEven);
		System.out.println("sum of Odd numbers"+sumOdd);
	}
}
