package com.nt.Day09;

import java.util.Arrays;

public class S14AnagramOrNot {

	public static void main(String[] args) {

		String str = "silent";

		String str2 = "listen";

		str = str.toLowerCase();

		str2 = str2.toLowerCase();

		char[] arr1 = str.toCharArray();
		char[] arr2 = str2.toCharArray();

		Arrays.sort(arr1);

		Arrays.sort(arr2);

		boolean isAnagram = Arrays.equals(arr1, arr2);

		if (isAnagram) {

			System.out.println("String is Anagram");
		} else {

			System.out.println("String is not Anagram");
		}

	}
}
