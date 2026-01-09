package com.nt.array;

public class RotateByOnePostion09 {

	
	//Rotate an array by one position to the left
	
	
	public static void main(String[] args) {
		
		int[]arr = {2, 8, 1, 7, 5};
        int first = arr[0];
        
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
        
        System.out.print("Array after one left rotation: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}