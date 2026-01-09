package com.nt.array.serchingSorting;

public class FirstOccureneceBinarySearch {

	//Find First Occurrence using Binary Search
	
	
	public static void main(String[] args) {
	
		  int[] arr = {1, 2, 4, 4, 4, 7, 9};
	        System.out.println("First occurrence at index: " + findFirstOccurrence(arr, 4));
	    }
	
			public static int findFirstOccurrence(int[] arr, int key) {
			    int low = 0, high = arr.length - 1, result = -1;
			
			    while (low <= high) {
			        int mid = low + (high - low) / 2;
			        if (arr[mid] == key) {
			            result = mid;
			            high = mid - 1;
			        } else if (arr[mid] < key) {
			            low = mid + 1;
			        } else {
			            high = mid - 1;
			        }
			      }
			    return result;
		}
	}