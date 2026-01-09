package com.nt.Day01;

public class D01CheckArrayIsSortedOrNot {

    public static void main(String[] args) {
        
        int[] arr = {45, 67, 89, 54, 62, 32, 14, 56, 78, 85};
        
        boolean isAscending = true;  // Flag to check ascending order
        boolean isDescending = true; // Flag to check descending order

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                isAscending = false; // Not in ascending order
            }
            if (arr[i] < arr[i + 1]) {
                isDescending = false; // Not in descending order
            }
        }

        if (isAscending) {
            System.out.println("Array is sorted in ascending order.");
        } else if (isDescending) {
            System.out.println("Array is sorted in descending order.");
        } else {
            System.out.println("Array is not sorted.");
        }
    }
}
