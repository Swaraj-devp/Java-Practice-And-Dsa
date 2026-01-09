package com.nt.array.test01;

public class Demo03 {

	//write a program to sum of all element in array
	public static void main(String[] args) {
		int[]arr= {1,2,3,4,5,11,6,7,89,10};
		
		int sum=arr[0];
		
		for (int num : arr) {
			
			sum +=num;
		}
		
		System.out.println("summation of element in array is : "+sum);
	}
}
