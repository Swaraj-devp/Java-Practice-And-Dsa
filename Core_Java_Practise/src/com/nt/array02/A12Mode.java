package com.nt.array02;

import java.util.HashMap;
import java.util.Map;

public class A12Mode {

	//Find the Mode of an Array
	
	public static void main(String[] args) {
		 int[] numbers = {1, 3, 3, 2, 2, 2, 4, 5};

		 HashMap<Integer, Integer> frequencyMap = new HashMap<>();
	        
	        
	        for (int number : numbers) {
	            frequencyMap.put(number, frequencyMap.getOrDefault(number, 0) + 1);
	        }

	       
	        int mode = numbers[0];
	        int maxCount = 0;

	        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
	            if (entry.getValue() > maxCount) {
	                maxCount = entry.getValue();
	                mode = entry.getKey();
	            }
	        }

	        System.out.println("The mode is: " + mode);
	    }
}