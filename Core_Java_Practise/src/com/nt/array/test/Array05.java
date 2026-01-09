package com.nt.array.test;

public class Array05 {

	//Write a program to reverse element of array
	
	
	public static void main(String[] args) {
		
		int[]arr= {2,3,4,5,6,7,8,9,10};
		
		for (int i = 0; i < arr.length/2; i++) {
			
			int temp=arr[i];
			arr[i]=arr[arr.length-i-1];
			arr[arr.length-i-1]=temp;
			
			
			
		}
			
			 System.out.print("Reversed array: ");
		        for (int num : arr) {
		        	 System.out.print(num + " ");
		        }
		       
		}
	}

