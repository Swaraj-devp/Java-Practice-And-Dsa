package com.nt.array;

public class SmallestElement02 {

	//Find the smallest element in an array
	
	public static void main(String[] args) {
		
	
	int arr[]= {11,23,45,25,565,57,89,87,85,56,25,99};
	
	  int min=arr[0];
	  
	  for (int i = 0; i < arr.length; i++) {
		  
		  if (arr[i]<min) {
			  
			  min=arr[i];
			
		}

	} 
	  System.out.println(min);
			
			
	}
}
