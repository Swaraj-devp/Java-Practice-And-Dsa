package com.nt.impDsa;

public class Dsa06MissingNumberInArray {

//	 Find Missing Number in an Array
//	 Given an array of n-1 numbers from 1 to n, find the missing number.

	public static void main(String[] args) {
		
		int [] arr= {1,2,3,5,6,7,8,9,10};
		
		int n=arr.length+1;
		
		int expectedSum=n*(n+1)/2; //formula for find missing number
		
		int actualSum=0;
		
		for (int num : arr) {
			
			actualSum+=num;
		}
		
		int missingNumber=expectedSum-actualSum;
		
		
		System.out.println("Missing number in arraY IS :" +missingNumber);
	}
	
	
}
