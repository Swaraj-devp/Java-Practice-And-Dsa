package com.nt.array;

import java.util.HashMap;

public class FrequencyOfEachCharacter19 {
//Find the Frequency of Each Character in a String
	
	
	        public static void main(String[] args) {
		
		
		 String str = "programming";
	        HashMap<Character, Integer> frequencyMap = new HashMap<>();

	        for (char c : str.toCharArray()) {
	            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
	        }

	        System.out.println("Character frequency: " + frequencyMap);
	    }
	}

