package com.nt.Array;

import java.util.Arrays;
import java.util.Scanner;

public class A01ReturnIndicesOfTwoNumbers {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter target Number:");
        int target = sc.nextInt();
        sc.close(); // Close the Scanner to prevent resource leak

        int[] result = twoSum(arr, target);

        System.out.println(Arrays.toString(result)); // Properly print the array
    }

    private static int[] twoSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 }; // Return [-1, -1] if no pair found
    }
}
