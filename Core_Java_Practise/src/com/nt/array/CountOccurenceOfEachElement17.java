package com.nt.array;

import java.util.HashMap;

public class CountOccurenceOfEachElement17 {
//Count the Occurrences of Each Element in an Array
	
	public static void main(String[] args) {
		int[] numbers = {10, 20, 10, 30, 20, 40};

        HashMap<Integer, Integer> occurrences = new HashMap<>();
        for (int number : numbers) {
            occurrences.put(number, occurrences.getOrDefault(number, 0) + 1);
        }

        System.out.println("Occurrences: " + occurrences);
    }
}

//occurrences means how many time this element is appears in array