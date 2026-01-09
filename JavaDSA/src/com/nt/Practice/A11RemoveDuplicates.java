package com.nt.Practice;

public class A11RemoveDuplicates {

	public static void main(String[] args) {

		String str = "swaraj";

		StringBuilder result = new StringBuilder();

		for (int i = 0; i < args.length; i++) {
			char ch = str.charAt(i);

			boolean isDuplicate = false;
			for (int j = 0; j < result.length(); j++) {
				if (result.charAt(j) == ch) {
					isDuplicate = true;
					break;
				}
			}
			if (!isDuplicate) {
				result.append(ch);
			}
		}

		System.out.println("Original String: " + str);
		System.out.println("String after removing duplicates: " + result.toString());

	}

}
