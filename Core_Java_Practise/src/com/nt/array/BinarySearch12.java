package com.nt.array;

import java.util.Arrays; // Importing Arrays for sorting

public class BinarySearch12 {
    public static void main(String[] args) {
        // Unsorted array
        int[] arr = {1, 2, 5, 89, 11, 55, 66, 7, 8}; 
        int target = 7;

        // Sort the array before applying binary search
        Arrays.sort(arr); // Sorts the array in ascending order

        // Print the sorted array for verification
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // Perform binary search
        int index = binarySearch(arr, target);

        // Print the result
        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        // Binary search loop
        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check if the target is at the middle
            if (arr[mid] == target) {
                return mid; // Return the index if found
            } else if (arr[mid] < target) {
                left = mid + 1; // Narrow search to the right half
            } else {
                right = mid - 1; // Narrow search to the left half
            }
        }

        return -1; // Return -1 if the target is not found
    }
}
