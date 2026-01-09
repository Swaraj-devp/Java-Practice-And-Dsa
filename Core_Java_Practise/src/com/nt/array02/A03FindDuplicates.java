package com.nt.array02;

public class A03FindDuplicates {

	//Find Duplicate Elements in an Array
	
	
	public static void main(String[] args) {
		
		int []numbers= {2,3,4,5,6,7,8,9,2,6,4,5};
		
		System.out.println("duplicate elements");
		
		for (int i = 0; i < numbers.length; i++) {
			
			for (int j = i+1; j < numbers.length; j++) {
				if (numbers[i] == numbers[j]) {
					System.out.println(numbers[i]);
				}
			}
		}
	}
}
