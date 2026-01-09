package com.nt.array;

import java.util.Arrays;

public class MergeArray18 {

	//Merge Two Arrays into a Single Array
	
	
	public static void main(String[] args) {
		
		int[] arr1 = {10, 20, 30};
        int[] arr2 = {40, 50, 60};

        int[] mergedArray = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, mergedArray, 0, arr1.length);
        System.arraycopy(arr2, 0, mergedArray, arr1.length, arr2.length);
        

        System.out.println("Merged Array: " + Arrays.toString(mergedArray));
    
	}
}
