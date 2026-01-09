package com.nt.Day01;

public class SD01CheckStringIsPalindrome {

	public static void main(String[] args) {

		String str = "Madam";

		int left = 0;

		int right = str.length() - 1;

		boolean IsPalindrome = true;

		while (left < right) {

			if (str.charAt(left) != str.charAt(right)) {

				IsPalindrome = false;

				break;
			}
			left++;
			right--;

		}
		if (IsPalindrome) {

			System.out.println("String is palindrome");
		} else {

			System.out.println("String is not palindrome");
		}
	}
}
