package com.nt.Day09;

public class S06WithoutInbuiltUpperLower {

	public static void main(String[] args) {

		String str = "JHLBGASDACBjhgvghj";

		String result = "";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
				ch = (char) (ch - 32); // Convert to uppercase
			}
			result += ch;
		}
		System.out.println("Uppercase: " + result);
		
		String result1 = "";
		
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				ch = (char) (ch + 32); // Convert to uppercase
			}
			result1 += ch;
		}
		System.out.println("Lowercase: " + result1);

	}
}
