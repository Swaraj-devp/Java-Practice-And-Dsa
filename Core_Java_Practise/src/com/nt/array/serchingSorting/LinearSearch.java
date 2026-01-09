package com.nt.array.serchingSorting;

public class LinearSearch {

	
	//write  program for perform liner search on  array
	
	public static void main(String[] args) {
		
		int[] arr = {1, 4, 5, 7, 9};
        int key = 5;
        int index = search(arr, key);
        System.out.println("Element found at index: " + index);
	}

	public static int search(int[] arr, int key) {
		for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    	}
}
