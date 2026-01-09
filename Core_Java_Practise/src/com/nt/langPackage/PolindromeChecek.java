package com.nt.langPackage;

public class PolindromeChecek {
//Write a Java program that checks if a given string is a palindrome using methods from the String class.
	public static void main(String[] args) {
		
		String str ="madam";
		
		boolean isPalindrome =isPalindrome(str);
		 System.out.println("Is the string a palindrome? " + isPalindrome);
    }

    public static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}
