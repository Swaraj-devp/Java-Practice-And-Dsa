package com.nt.Sorting;

public class Sorting05QuickSort {

    // Method to partition the array and return the index of the pivot
    public static int partition(int arr[], int low, int high) {

        int pivot = arr[high]; // Choose the last element as the pivot

        int i = low - 1; // Index of the smaller element, starting from one before 'low'

        // Iterate over the array from 'low' to 'high - 1'
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) { // If the current element is smaller than the pivot
                i++; // Move the index of smaller element up

                // Swap arr[i] and arr[j] to move smaller element to the left
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        i++; // Increment 'i' to place the pivot in the correct position

        // Swap the pivot with the element at index 'i' to place it correctly
        int temp = arr[i];
        arr[i] = pivot;
        arr[high] = temp;

        return i; // Return the index of the pivot
    }

    // Recursive QuickSort method to sort the array
    public static void quickSort(int arr[], int low, int high) {
        if (low < high) { // Only proceed if there are elements to sort

            // Partition the array and get the pivot index
            int pivotidx = partition(arr, low, high);

            // Recursively sort elements before and after the pivot
            quickSort(arr, low, pivotidx - 1); // Sort left of pivot
            quickSort(arr, pivotidx + 1, high); // Sort right of pivot
        }
    }

    public static void main(String[] args) {

        int[] arr = {6, 3, 9, 5, 2, 8}; // Sample array to sort

        int n = arr.length;

        // Sort the array using QuickSort
        quickSort(arr, 0, n - 1);

        // Print the sorted array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println(); // New line after printing the array
    }
}
