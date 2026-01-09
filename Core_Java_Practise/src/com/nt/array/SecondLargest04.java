package com.nt.array;

public class SecondLargest04 {
	
	//second largest element in array
	
    public static void main(String[] args) {
        int[] arr = {2, 8, 1, 7, 5};
        int max = Integer.MIN_VALUE, secondMax = Integer.MIN_VALUE;
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }
        
        System.out.println("Second largest element: " + secondMax);
    }
}
