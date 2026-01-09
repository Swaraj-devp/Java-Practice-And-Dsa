package com.nt.Day08;

public class S07ReverseStringWithoutUsingSplit {

	public static void main(String[] args) {
		String str = "I LOVE INDIA";
		String reverse = "";

		int end = str.length();

		for (int i = str.length() - 1; i >= 0; i--) {
			if (str.charAt(i) == ' ' || i == 0) {
				int start;

				if (i == 0) {
					start = i;
				} else {
					start = i + 1;
				}

				reverse += str.substring(start, end) + " ";

				end = i;
			}
		}

		System.out.println(reverse.trim());
	}
}
