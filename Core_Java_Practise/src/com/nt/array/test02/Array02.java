package com.nt.array.test02;

public class Array02 {

	//Sort an Array Using Selection Sort
	
	public static void main(String[] args) {
		
		int []arr= {61,22,53,64,75,86,97,48,39};
		
		 
		Array02.selctionSort(arr);
		
		System.out.println("Sorted Array using Selction Sort: ");
		for (int num : arr) {
			
			System.out.println(num +" ");
		}
	}

	public static void selctionSort(int[] arr) {
		int n=arr.length;
		
		for (int i = 0; i < n-1; i++) {
			
			int minIndex=i;
			
			for (int j = i+1; j < n; j++) {
				
				if (arr[j]<arr[minIndex]) {
					
					minIndex=j;
				}
			}
			
			int temp=arr[minIndex];
			arr[minIndex]=arr[i];
			arr[i]=temp;
			
		}
		
	}
	
	
	
}

