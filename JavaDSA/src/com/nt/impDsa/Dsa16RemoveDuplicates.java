package com.nt.impDsa;

import java.util.Arrays;

public class Dsa16RemoveDuplicates {

    // Program to remove duplicate elements from an array

    public static void main(String[] args) {
        // Step 1: Define the input array
        int[] arr = {1, 22, 33, 33, 33, 22, 45, 56, 66, 7, 76};

        // Step 2: Sort the array
        // Sorting ensures that duplicate elements are adjacent
        Arrays.sort(arr);

        // Step 3: Initialize a variable `j` to track the index for unique elements
        int j = 0;

        // Step 4: Loop through the array to identify and keep unique elements
        for (int i = 0; i < arr.length - 1; i++) {
            // Compare the current element with the next element
            if (arr[i] != arr[i + 1]) {
                // If the current element is not equal to the next, it is unique
                // Place the unique element at index `j` and increment `j`
                arr[j++] = arr[i];
            }
        }

        // Step 5: Add the last element of the array to the result
        // The last element is always part of the unique set since duplicates are adjacent
        arr[j++] = arr[arr.length - 1];

        // Step 6: Print the array up to index `j` to display unique elements
        for (int i = 0; i < j; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
