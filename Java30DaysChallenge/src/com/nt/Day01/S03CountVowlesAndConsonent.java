package com.nt.Day01;

public class S03CountVowlesAndConsonent {

	
	public static void main(String[] args) {
		
		
		String str = "adihqwnkgahfbwdinhatgfwc";
		
		str =str.toLowerCase();
		
		int vowelcount =0;
		
		int consonentCount = 0;
		
		String vowels =" ";
		
		String consonent =" ";
		
		for (int i = 0; i < str.length(); i++) {
			
		
			char ch = str.charAt(i);
			
			
			if (ch >= 'a' && ch <= 'z' && ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
				
				consonentCount ++;
				
				consonent += ch +" ";
			}
			
			else {
				
				vowelcount ++;
				
				vowels +=ch +" ";
			}
			
		}
		
		System.out.println("consonent Count :" + consonentCount + "  " + consonent);

		System.out.println("Vowel Count : " + vowelcount + " " + vowels);
		
	}
}
