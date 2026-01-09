package com.nt.Day01;

public class D01CountOccurenceOfEachElement {


	    public static void main(String[] args) {
	        // Example array
	        int[] arr = {1, 2, 3, 2, 1, 5, 1, 3, 3, 2, 4, 5};

	        // Array to track visited elements
	        boolean[] visited = new boolean[arr.length];

	        System.out.println("Element occurrences:");

	        for (int i = 0; i < arr.length; i++) {
	            // Skip this element if it's already been counted
	            if (visited[i]) {
	                continue;
	            }

	            int count = 1; // Initialize count for the current element

	            // Compare the current element with the rest of the array
	            for (int j = i + 1; j < arr.length; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                    visited[j] = true; // Mark the duplicate as visited
	                }
	            }

	            // Print the element and its count
	            System.out.println(arr[i] + " occurs " + count + " times");
	        }
	    }
	

}
