package com.nt.Day02;

public class A13StringContainsDigit {

	public static void main(String[] args) {

		String str = "ABJVASDV0U235U2346U";

		boolean containsDigits = false;
		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (ch >= '0' && ch <= '9') {

				containsDigits = true;
				System.out.println("Digit Found : " + ch);
			}

		}

		if (containsDigits) {
			System.out.println("The string contains digits.");
		} else {
			System.out.println("The string does not contain any digits.");
		}
	}

}
