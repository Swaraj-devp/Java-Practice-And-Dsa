package com.nt.Day02;

public class A03FindIntersection {

	public static void main(String[] args) {
		
		int []  arr = {2,44,5,6,78,9,6,43,12,65};
		
		int []  arr2 = {2,44,5,43,12,65};
		
		
		for (int i = 0; i < arr.length; i++) {
			
			for (int j = 0; j < arr2.length; j++) {
				
				if (arr[j]==arr[i]) {
					
					System.out.print(" Intersection Of Two arrays "+arr[i]+" ");
				}
			}
		}
	}
}
