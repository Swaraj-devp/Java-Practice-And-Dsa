package com.nt.Array;

import java.util.Arrays;

public class Array15MergeTwoSortedArray {


		
	

		    public static void main(String[] args) {
		        int arr1[] = {1, 3, 5, 7};
		        int arr2[] = {2, 4, 6, 8};

		        // Merge the two sorted arrays
		        int[] mergedArray = mergeSortedArrays(arr1, arr2);

		        // Print the merged sorted array
		        System.out.println("Merged Sorted Array: " + Arrays.toString(mergedArray));
		    }

		    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
		        int n = arr1.length;
		        int m = arr2.length;

		        // Create a new array to hold the merged result
		        int[] merged = new int[n + m];

		        int i = 0, j = 0, k = 0;

		        // Merge the arrays using two pointers
		        while (i < n && j < m) {
		            if (arr1[i] <= arr2[j]) {
		                merged[k++] = arr1[i++];
		            } else {
		                merged[k++] = arr2[j++];
		            }
		        }

		        // If any elements are left in arr1
		        while (i < n) {
		            merged[k++] = arr1[i++];
		        }

		        // If any elements are left in arr2
		        while (j < m) {
		            merged[k++] = arr2[j++];
		        }

		        return merged;
		    }
		}
