package com.nt.array03;

import java.util.Arrays;

public class String14Compare {

	//Compare Two String Arrays and Check if They Are Equal
	
	
	public static void main(String[] args) {
		
		
		String[] array1 = {"apple", "banana", "kiwi"};
        String[] array2 = {"apple", "banana", "kiwi"};

        if (Arrays.equals(array1, array2)) {
            System.out.println("The arrays are equal.");
        } else {
            System.out.println("The arrays are not equal.");
        }
    }
}
