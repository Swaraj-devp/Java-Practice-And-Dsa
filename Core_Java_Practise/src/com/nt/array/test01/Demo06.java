package com.nt.array.test01;

public class Demo06 {

	//Write a program to check specific element exist in given array
	
	
	public static void main(String[] args) {
		
		int []arr= {1,2,3,4,5,6,7,8,9,10};
		
		int serchElement =8;
		
		boolean isFound=false;
		
		
		for (int i : arr) {
			if (i==serchElement) {
				isFound=true;
				
			}
		}
		
		if (isFound) {
			
			System.out.println("element present in array");
		}
		else {
			
			System.out.println("element is not present in array");
		}
		
		
		
	}
}
