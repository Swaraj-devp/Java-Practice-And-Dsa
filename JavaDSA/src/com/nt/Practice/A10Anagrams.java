package com.nt.Practice;

import java.util.Arrays;

public class A10Anagrams {

	//Check if Two Strings are Anagrams
	
	
	 public static void main(String[] args) {
	        String str1 = "listen";
	        String str2 = "silent";

	        char[] charArray1 = str1.toCharArray();
	        char[] charArray2 = str2.toCharArray();

	        Arrays.sort(charArray1);
	        Arrays.sort(charArray2);

	        if (Arrays.equals(charArray1, charArray2)) {
	            System.out.println("The strings are anagrams.");
	        } else {
	            System.out.println("The strings are not anagrams.");
	        }
	    }
}
//anagrams means  words or phrases formed by *rearranging the letters of another word or phrase