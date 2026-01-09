package com.nt.String;

import java.util.Scanner;

public class String03CountVowels {
	// Java Program to Count Number of Vowels
	// in a String in a iterative way

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String here");
		String str = sc.next();
		str = str.toLowerCase();
		int count = 0;

		StringBuilder vowels = new StringBuilder();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			// check if char[i] is vowel
			  if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
		          	// count increments if there is vowel in
				// char[i]
				count++;
				
				vowels.append(ch).append(" ");
			}
		}

		// display total count of vowels in string
		System.out.println(
			"Total no of vowels in string are: " + count);
		
		System.out.println("Voewls are "+ vowels.toString());
	}
}
