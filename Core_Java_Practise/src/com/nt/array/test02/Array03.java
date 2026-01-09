package com.nt.array.test02;

public class Array03 {

	//Implement Binary Search to Find an Element in a Sorted Array 
	
	
	public static void main(String[] args) {
		
		int []arr= {1,23,45,21,24,65,67,43,45,89,76,56,78};
		
		int target=45;
		
		int result =binarySearch(arr,target);
		
		if (result==-1) {
			
			System.out.println("element is not present in array");
		}
		else {
			
			System.out.println("element present in array");
		}
	}

	public static int binarySearch(int[] arr, int target) {
		 int left = 0, right = arr.length - 1;
		 
		 while (left <= right) {
	            int mid = left + (right - left) / 2;
	            if (arr[mid] == target)
	                return mid;
	            if (arr[mid] < target)
	                left = mid + 1;
	            else
	                right = mid - 1;
	        }
		return -1;
	}
}
