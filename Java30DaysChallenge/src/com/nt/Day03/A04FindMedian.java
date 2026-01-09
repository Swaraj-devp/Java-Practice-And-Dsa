package com.nt.Day03;

import java.util.Arrays;

public class A04FindMedian {

    public static void main(String[] args) {

        int[] arr = { 3,5,9,11,37,44 };

        // Sort the array
        Arrays.sort(arr);
        int n = arr.length;
        double median;

        // Check if the array length is odd or even and compute the median
        if (n % 2 == 1) {
            median = arr[n / 2];  // For odd length, median is the middle element
        } else {
            median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0;  // For even length, median is the average of the two middle elements
        }

        // Print the median
        System.out.println("Median: " + median);
    }
}
