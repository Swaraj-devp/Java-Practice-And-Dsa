package com.nt.array.test;

public class Array06 {

	//Write a program to check specific element exist in given array
	
	public static void main(String[] args) {
		

	int []arr= {1,2,3,4,5,6,7,8,9};
	
	int serchElement=81;
	
	boolean found=false;
	
	
	for (int i :arr) {
		if(i==serchElement) {
			found=true;
			break;
		}
	}
	
	
	if (found) {
		
		System.out.println("this element is present in array");
	}
	
	else {
		
		System.err.println("Element is not present in arraY");
	}
	
	
   
	
}
}