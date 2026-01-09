package com.nt.Day02;

public class A11StringRemoveDuplicate {

	public static void main(String[] args) {

		String str = "SWARaJ";

		str = str.toLowerCase();

		char ch;

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {

			ch = str.charAt(i);

			boolean isDuplicate = false;

			for (int j = 0; j < sb.length(); j++) {

				if (sb.charAt(j) == ch) {

					isDuplicate = true;
					break;
				}
			}

			if (!isDuplicate) {

				sb.append(ch);
			}

		}

		System.out.println("Original String: " + str);
		System.out.println("String after removing duplicates: " + sb.toString());

	}
}
