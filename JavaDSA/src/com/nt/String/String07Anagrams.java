package com.nt.String;

import java.util.Arrays;

public class String07Anagrams {

	public static void main(String[] args) {
		
	
		String str1="listen";
		String str2 ="silent";
		
		char[] charArr1 =str1.toCharArray();
		
		char[]charArr2 =str2.toCharArray();
		
		Arrays.sort(charArr1);
		
		Arrays.sort(charArr2);
		
		if (Arrays.equals(charArr1, charArr2)) {
			
			 System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        
		}
	}
	
}
