package com.nt.Practice;

import java.util.Scanner;

public class A06CountOvels {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String");

		String str = sc.nextLine();
		str = str.toLowerCase();
		int count = 0;

		String vowels =" ";

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {

				count++;

				vowels +=ch+" ";

			}
		}

		System.out.println("Total no of vowels in string are: " + count);

		System.out.println("Voewls are " + vowels.toString());

	}

}
