package com.nt.Arrays;

import java.util.HashMap;

public class FrequencyString {

	
	public static void main(String[] args) {
		
		
		String str ="ppeeuuuuaaabnnee";
		
	
		HashMap<Character, Integer> frequency = new HashMap<Character, Integer>();
	
		
		for (int i = 0; i < str.length(); i++) {
			
			char c =str.charAt(i);
			
			c=Character.toLowerCase(c);
			
			if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
				
				frequency.put(c,frequency.getOrDefault(c, 0)+1);
				
				
			}
		}
		
		for (char vowel : frequency.keySet()) {
			
			System.out.println(vowel+" "+ frequency.get(vowel));
		}
	}
}
