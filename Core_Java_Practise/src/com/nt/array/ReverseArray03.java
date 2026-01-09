package com.nt.array;

import java.util.Scanner;

public class ReverseArray03 {
	
	//reverse an array 
    public static void main(String[] args) {
		/* int[] arr = {2, 8, 1, 7, 5}; */
    	
    	
    	Scanner  sc = new Scanner(System.in);
    	
    	System.out.println("Enter the size of array ");
    	
    	int size = sc.nextInt()
;
    	
    	int []arr = new int[size]; 
    	
    	 System.out.println("Enter " + size + " elements:");
    	 
    	 for (int i = 0; i < size; i++) {
             arr[i] = sc.nextInt();
         }

    	 
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
        
        System.out.print("Reversed array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
