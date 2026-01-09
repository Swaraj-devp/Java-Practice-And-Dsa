package com.nt.Day02;

import java.util.Arrays;

public class A05MergeTwoSortedArrays {

	public static void main(String[] args) {
		
		int[] arr ={1,3,5,7,9,11};
		
		int[] arr2 ={2,4,6,8,10};
		
		
		int [] mergedArray =mergeSortedArrays(arr,arr2);
		
		   // Print the merged sorted array
        System.out.println("Merged Sorted Array: " + Arrays.toString(mergedArray));
  
	}

	private static int[] mergeSortedArrays(int[] arr, int[] arr2) {
		int n=arr.length;
		int m =arr2.length;
		
		int [] merged =new int[n+m];
		
		 int i = 0, j = 0, k = 0;
		 
		 
		 // Merge the arrays using two pointers
	        while (i < n && j < m) {
	            if (arr[i] <= arr2[j]) {
	                merged[k++] = arr[i++];
	            } else {
	                merged[k++] = arr2[j++];
	            }
	        }
	        
	        // If any elements are left in arr1
	        while (i < n) {
	            merged[k++] = arr[i++];
	        }

	        // If any elements are left in arr2
	        while (j < m) {
	            merged[k++] = arr2[j++];
	        }

		return merged;
	}
}
