package com.nt.Day01;

public class A06ArrayIsSortedOrNot {

	
	public static void main(String[] args) {
		
		int[] arr = { 1, 2, 3, 4, 5,7,6 };
		
		boolean result = isSorted(arr);
		
		System.out.println("Is The Array is Sorted ?"+  result);
		
	}

	private static boolean isSorted(int[] arr) {
		
		for (int i = 0; i < arr.length-1; i++) {
			
			if (arr[i] >arr[i+1]) {
				
				return false;
			}
		}
		return true;
	}
}
