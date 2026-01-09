package com.nt.ArrayPractice;

public class Arr14Union {


	    public static void main(String[] args) {

	        int arr1[] = { 2, 3, 6, 7, 9, 11 };
	        int arr2[] = { 4, 6, 8, 9, 12 };

	        // Find the union of both arrays
	        int[] union = findUnion(arr1, arr2);

	        // Print the union
	        System.out.print("Union of two arrays: ");
	        for (int num : union) {
	            System.out.print(num + " ");
	        }
	    }

	    // Method to find the union of two arrays
	    public static int[] findUnion(int[] arr1, int[] arr2) {

	        // Create an array to store the union of both arrays
	        int[] tempUnion = new int[arr1.length + arr2.length];
	        int index = 0;

	        // Add all elements from arr1 to tempUnion
	        for (int i = 0; i < arr1.length; i++) {
	            tempUnion[index++] = arr1[i];
	        }

	        // Add elements from arr2 to tempUnion only if they are not already present
	        for (int i = 0; i < arr2.length; i++) {
	            boolean isDuplicate = false;

	            // Check if arr2[i] is already in tempUnion
	            for (int j = 0; j < index; j++) {
	                if (tempUnion[j] == arr2[i]) {
	                    isDuplicate = true;
	                    break;
	                }
	            }

	            // If not duplicate, add it to tempUnion
	            if (!isDuplicate) {
	                tempUnion[index++] = arr2[i];
	            }
	        }

	        // Create a new array to hold the final union without unused spaces
	        int[] union = new int[index];
	        for (int i = 0; i < index; i++) {
	            union[i] = tempUnion[i];
	        }

	        return union;
	    }
	}
