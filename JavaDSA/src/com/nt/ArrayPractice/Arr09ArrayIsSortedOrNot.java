package com.nt.ArrayPractice;

public class Arr09ArrayIsSortedOrNot {

	
	public static void main(String[] args) {
		
		
		int []  arr = {1,3,5,6,3,2,4,6,7};
		
		boolean isSorted =false;
		
		for (int i = 0; i < arr.length-1; i++) {
			
			
			if (arr[i] <arr[i+1]) {
				
				isSorted =true;
			}else {
				isSorted =false;
				
			}
		}
		
		if (isSorted) {
			
			System.out.println("Array is Sorted");
		}else {
			
			System.out.println("Array Is Not Sorted");
		}
	}
}
