package com.nt.MostlyAsked;

import java.util.Scanner;

public class A02PolinDromeCheckString {

//	2. Palindrome Check
//	Write a Java function to check if a string is a palindrome (reads the same forward and backward).
//
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter A String to Check if it's Polindrome");
		
		String input = sc.next();
		
		boolean isPalindrome =checkPalindrome(input); //Calls the method checkPalindrome with the user input (input) as the argument.
		
		if (isPalindrome) {
			
			System.out.println("String is a palindrome");
		}
		else {
			
			System.out.println("String is not palindrome");
		}
		
	}

public static boolean checkPalindrome(String str) {//Declares a static method checkPalindrome that returns a boolean (true or false).
	
	 str =str.toLowerCase().replaceAll("\\s", "");//The string is converted to lowercase using .toLowerCase() to ignore case sensitivity.
	 //Spaces are removed using .replaceAll("\\s", "") to handle multi-word palindromes
	 
	 
	 int left = 0;///left: Points to the first character (index 0).
     int right = str.length() - 1;//right: Points to the last character (index str.length() - 1).
     
     
     while (left < right) {//Runs as long as left is less than right, meaning the pointers haven’t crossed.
         if (str.charAt(left) != str.charAt(right)) { //Compares the characters at positions left and right.
             return false; // Not a palindrome
         }
         //Moves the left pointer one step forward (left++) and the right pointer one step backward (right--) to check the next pair of characters.
         left++;
         right--;
     }
     return true; // The string is a palindrome
 
	
}
}
