package com.nt.String;

public class String07Anagrams01 {

	public static void main(String[] args) {

		String str1 = "silent";

		String str2 = "listen";

		if (areAnagrams(str1, str2)) {

			System.out.println("The strings are anagrams");
		} else {

			System.out.println("The Strings are not anagrams");
		}
	}

	private static boolean areAnagrams(String str1, String str2) {

		if (str1.length() != str2.length()) {

			System.out.println("String length are not equal");
			return false;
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
