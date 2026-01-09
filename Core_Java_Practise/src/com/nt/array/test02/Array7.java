package com.nt.array.test02;

import java.util.HashMap;

public class Array7 {

	
	//Find the Frequency of Each Element in the Array 
	
	 public static void main(String[] args) {
	        int[] arr = {1, 2, 2, 3, 3, 3};
	        countFrequency(arr);
	    }

	    public static void countFrequency(int[] arr) {
	        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
	        for (int num : arr) {
	            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
	        }

	        for (HashMap.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
	            System.out.println("Element " + entry.getKey() + " occurs " + entry.getValue() + " times");
	        }
	    }
	}
