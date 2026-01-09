package com.nt.array;

public class SumOfElement06 {

	//sum of elements in array
	public static void main(String[] args) {
		
		int[] arr= {9,8,7,6,5,4,1,2,3,78};
		
		
		int sum=0;
		
		for (int i : arr) {
			sum+=i;
		}
		
		System.out.println(sum);
		
	}
}
