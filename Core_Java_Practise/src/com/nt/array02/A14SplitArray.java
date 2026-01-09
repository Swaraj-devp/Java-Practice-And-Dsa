package com.nt.array02;

import java.util.Arrays;

public class A14SplitArray {
//Split an Array into Two Equal Halves
	
	public static void main(String[] args) {
		
		int[]array = {1, 2, 3, 4, 5, 6};
		
		
		int middle = array.length / 2;

       
        int[] firstHalf = Arrays.copyOfRange(array, 0, middle);
        int[] secondHalf = Arrays.copyOfRange(array, middle, array.length);

       
        System.out.println("First half: " + Arrays.toString(firstHalf));
        System.out.println("Second half: " + Arrays.toString(secondHalf));
    
	}
}
