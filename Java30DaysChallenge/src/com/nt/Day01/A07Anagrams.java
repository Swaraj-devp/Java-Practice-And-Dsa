package com.nt.Day01;

import java.util.Arrays;

public class A07Anagrams {

	
	public static void main(String[] args) {
		
		String str = "silent";
		
		String str2  = "listen";
		
		
		char [] charArray = str.toCharArray();
		
		char [] charArray2 = str.toCharArray();
		
		
		Arrays.sort(charArray);
		
		Arrays.sort(charArray2);

	
		
		if (Arrays.equals(charArray, charArray2)) {
			
			System.out.println("String are Anagrams");
		}else {
			
			System.out.println("String are Not Anagrams");
		}
	}
	
	
}
