package com.nt.impDsa;

public class Dsa11AnagramsCheck {

//	11. Anagram Check
//	Write a Java program to check if two strings are anagrams of each other.

	public static void main(String[] args) {

		String str1 = "Silent";

		String str2 = "listen";
		
		str1 =str1.toLowerCase();
		str2=str2.toLowerCase();

		if (areAnagarms(str1, str2)) {

			System.out.println("Strings are anagrams");
		} else {

			System.out.println("Strings are not anagrams");
		}
	}

	private static boolean areAnagarms(String str1, String str2) {

		if (str1.length() != str2.length()) {

			System.out.println("String is not anagrams");
		}

		int[] charCount = new int[256];

		for (int i = 0; i < str1.length(); i++) {
			charCount[str1.charAt(i)]++;

		}
		for (int i = 0; i < str2.length(); i++) {

			charCount[str2.charAt(i)]--;
		}

		for (int count : charCount) {
			if (count != 0) {
				return false;
			}
		}
		return true;
	}
}
