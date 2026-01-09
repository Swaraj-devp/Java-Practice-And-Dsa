package com.nt.array;

public class LinearSearch11 {

	//Implement linear search to find an element in an array.
	
	
	
	    public static void main(String[] args) {
	        int[] arr = {2, 8, 1, 7, 5};
	        int target = 7;
	        int index = linearSearch(arr, target);
	        
	        if (index != -1) {
	            System.out.println("Element found at index: " + index);
	        } else {
	            System.out.println("Element not found");
	        }
	    }

	    public static int linearSearch(int[] arr, int target) {
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == target) {
	                return i;
	            }
	        }
	        return -1;
	    }
	}


