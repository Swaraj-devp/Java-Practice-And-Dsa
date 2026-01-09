package com.nt.Day03;

import java.util.Arrays;

public class A03FindDuplicates {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 3, 4, 5, 6, 9};

        Arrays.sort(arr);  // Sorting helps in finding duplicates easily

        System.out.println("Duplicate elements are: ");
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) { // Compare adjacent elements
                System.out.print(arr[i] + " ");
                // Skip consecutive duplicates
                while (i < arr.length - 1 && arr[i] == arr[i + 1]) {
                    i++;
                }
            }
        }
        System.out.println();
        System.out.println("Using Another Methodd Find Duplicates");
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break; // To avoid printing the same duplicate multiple times
                }
            }
        }
    }
}


