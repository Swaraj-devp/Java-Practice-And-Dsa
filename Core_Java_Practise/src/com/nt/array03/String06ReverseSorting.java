package com.nt.array03;

import java.util.Arrays;
import java.util.Collections;

public class String06ReverseSorting {

	//Sort a String Array in Reverse Alphabetical Order
	
	public static void main(String[] args) {
        String[] fruits = {"apple", "banana", "grape", "orange", "kiwi"};
        Arrays.sort(fruits, Collections.reverseOrder());

        System.out.println("Sorted array in descending order:");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
    }
}
