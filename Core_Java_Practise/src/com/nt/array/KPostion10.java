package com.nt.array;

import java.util.Arrays;
// Rotate an array by k positions to the right

public class KPostion10 {
    public static void main(String[] args) {
        int[] arr = {2, 8, 1, 7, 5,2,5,8,9,6,5,3,54};
        int k =5 ; 

        k = k % arr.length;  

       
        reverse(arr, 0, arr.length - 1);
        
        reverse(arr, 0, k - 1);
       
        reverse(arr, k, arr.length - 1);

        System.out.println("Array after rotating by " + k + " positions to the right: " + Arrays.toString(arr));
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
