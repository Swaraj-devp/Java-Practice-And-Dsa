package com.nt.ArrayPractice;

public class Arr05Sum {

	public static void main(String[] args) {

		int[] arr = { 2, 3, 5, 4, 6, 8, 9, 3, 1 };

		int sum = 0;
		for (int i = 0; i < arr.length; i++) {

			
			sum +=arr[i];
		}
		
		System.out.println(sum);
	}
}
