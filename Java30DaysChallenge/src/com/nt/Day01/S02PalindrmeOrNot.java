package com.nt.Day01;

import java.util.Scanner;

public class S02PalindrmeOrNot {
	
	//A palindrome is a word, number, phrase, or sequence of characters that reads the same forward and backward.

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your  String here to check palindrome or not ");

		String str = sc.next();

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

			System.out.println("String is Palindrome");
		} else {

			System.out.println("String is not palindrome");
		}

	}
}
