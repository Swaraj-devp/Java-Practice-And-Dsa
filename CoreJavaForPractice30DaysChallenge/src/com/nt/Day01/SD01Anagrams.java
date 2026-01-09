package com.nt.Day01;

import java.util.Arrays;

public class SD01Anagrams {

	public static void main(String[] args) {

		String str = "silent";

		String str2 = "listen";

		char[] charArray = str.toCharArray();

		char[] charArray2 = str2.toCharArray();

		Arrays.sort(charArray);

		Arrays.sort(charArray2);

		if (Arrays.equals(charArray, charArray2)) {

			System.out.println("The Strings Are Anagrams");
		} else {

			System.out.println("The Strings Are Not Anagrams");
		}

	}
}
////optional \for sorting
//
//
//								// Convert the string to a character array
//								char[] charArray = str.toCharArray();
//								
//								// Implement bubble sort to sort the characters
//								for (int i = 0; i < charArray.length - 1; i++) {
//								    for (int j = 0; j < charArray.length - i - 1; j++) {
//								        if (charArray[j] > charArray[j + 1]) {
//								            // Swap the characters
//								            char temp = charArray[j];
//								            charArray[j] = charArray[j + 1];
//								            charArray[j + 1] = temp;
//								        }
//								    }
//								}
//								
//								// Convert the sorted character array back to a string
//								String sortedStr = new String(charArray);
//								
//								// Print the sorted string
//								System.out.println("Sorted string: " + sortedStr);