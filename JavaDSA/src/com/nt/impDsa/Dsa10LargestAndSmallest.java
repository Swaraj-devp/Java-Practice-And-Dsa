package com.nt.impDsa;

public class Dsa10LargestAndSmallest {

//	 Find Largest and Smallest Element in an Array
//	 Write a Java program to find the largest and smallest element in a given array.

	
	 public static void findLargestSmallest(int[] arr) {
	        // Check if the array is empty
	        if (arr.length == 0) {
	            System.out.println("Array is empty.");
	            return;
	        }

	        // Initialize largest and smallest to the first element
	        int largest = arr[0];
	        int smallest = arr[0];

	        // Iterate through the array to find the largest and smallest elements
	        for (int num : arr) {
	            if (num > largest) {
	                largest = num;  // Update largest if current number is greater
	            }
	            if (num < smallest) {
	                smallest = num; // Update smallest if current number is smaller
	            }
	        }

	        // Display the result
	        System.out.println("Largest element is: " + largest);
	        System.out.println("Smallest element is: " + smallest);
	    }

	    public static void main(String[] args) {
	        // Example array
	        int[] arr = {12, 45, 23, 89, 7, 56};

	        // Call the function to find and display the largest and smallest elements
	        findLargestSmallest(arr);
	    }
}
