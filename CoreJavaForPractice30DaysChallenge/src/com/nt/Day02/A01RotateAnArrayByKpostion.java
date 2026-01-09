package com.nt.Day02;

import java.util.Arrays;

public class A01RotateAnArrayByKpostion {

	
	public static void main(String[] args) {
		
		int []  arr = {2,44,5,6,78,9,6,43,12,65};
		 int k = 5;

         k = k % arr.length;

       // Reverse the entire array
       reverse(arr, 0, arr.length - 1);

       // Reverse the first k elements
       reverse(arr, 0, k - 1);

       // Reverse the remaining elements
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