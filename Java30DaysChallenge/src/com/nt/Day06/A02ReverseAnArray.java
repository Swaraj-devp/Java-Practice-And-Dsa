package com.nt.Day06;

public class A02ReverseAnArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
		
		for (int num : arr) {
			
			System.out.print(num+" ");
			
		}
		System.out.println();

		
		System.out.println("Reversed Array : ");
		for (int i = arr.length-1; i >=0; i--) {

			System.out.print(+arr[i] + " ");

		}
	}
}
