package com.nt.array.test02;

public class Array04 {

	//Search for an Element Using Linear Search 
	
	
	public static void main(String[] args) {
		 int[] arr = {2, 3, 4, 10, 40};
	        int target = 10;
	        int result = linearSearch(arr, target);
	        if (result == -1)
	            System.out.println("Element not present");
	        else
	            System.out.println("Element found at index " + result);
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