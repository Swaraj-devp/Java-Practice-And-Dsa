package com.nt.Day08;

public class S05StringReverse {

	public static void main(String[] args) {

		String str = "I LOVE INDIA";

		String[] words = str.split(" ");

		String reverse = " ";

		for (int i = words.length - 1; i >= 0; i--) {
			reverse += words[i] + " ";
		}

		System.out.println(reverse);

	}
}
