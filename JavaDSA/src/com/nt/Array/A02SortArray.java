package com.nt.Array;

public class A02SortArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 6, 8, 9, 5, 6, 4, 2, 5 };

        int temp;

        // Bubble Sort Algorithm
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) { // Swap if current element is greater than next
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Corrected printing logic
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
