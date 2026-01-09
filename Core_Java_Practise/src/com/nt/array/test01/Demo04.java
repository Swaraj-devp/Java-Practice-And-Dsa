package com.nt.array.test01;

public class Demo04 {

	//write a program to find an average of element in java
	
	public static void main(String[] args) {
		
		int[] arr= {1,2,3,4,5,6,7,8,9,10};
		
		int sum =arr[0];
		
		
		for (int num : arr) {
			
			sum +=num;
			
			
			
		}
		
		double average=(double)sum/arr.length;
		
		System.out.println(average);
	}
}
