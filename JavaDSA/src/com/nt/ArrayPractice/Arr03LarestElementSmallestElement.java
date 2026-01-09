package com.nt.ArrayPractice;

public class Arr03LarestElementSmallestElement {

	
	public static void main(String[] args) {
		
		int [] arr = {3,5,8,9,3,2,6,8,9,9,6};
		int max=0;
		int min =arr[0];
		for (int i = 0; i < arr.length; i++) {
			
			
			if (arr[i]>max) {
				
				max=arr[i];
			}else if (arr[i]<min) {
				
				min =arr[i];
			}
		}
		System.out.println(max);
		System.out.println(min);
	}
}
