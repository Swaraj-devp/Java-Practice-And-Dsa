package com.nt.DSA;

import java.util.Scanner;

public class DSA06FindMissingNumberinanArray {

	public static int findMissingNumber(int[] arr, int n) {
        // Calculate the sum of numbers from 1 to n
        int expectedSum = n * (n + 1) / 2;

        // Calculate the sum of the array elements
        int actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        // The missing number is the difference between the expected sum and the actual sum
        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input the value of n (the size of the array will be n-1)
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();
        
        // Initialize the array of n-1 numbers
        int[] arr = new int[n - 1];
        System.out.println("Enter the " + (n - 1) + " elements of the array:");
        
        for (int i = 0; i < n - 1; i++) {
            arr[i] = scanner.nextInt();
        }

        // Find and print the missing number
        int missingNumber = findMissingNumber(arr, n);
        System.out.println("The missing number is: " + missingNumber);

        scanner.close();
    }
}
