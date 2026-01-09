package com.nt.Day01;

public class A03SumOfAllElements {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

		int sum = 0;
		

		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];
		}

		System.out.println(sum);
		
		//Optional Method 

//		for (int num : arr) {
//
//			sum += num;
//		}
//
//		System.out.println(sum);

	}

}
