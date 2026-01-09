package com.nt.Day02;

import java.util.Scanner;

public class A15LongestWordInSentence {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter A String here");
		
		String str =sc.nextLine();
		
		String [] words = str.split(" ");
		
		String longestWord ="";
		
		
		for (int i = 0; i < words.length; i++) {
			
			
			if (words[i].length() >longestWord.length()) {
				
				longestWord =words[i];
			}
		}
		
		  // Print the result
        System.out.println("The longest word is: " + longestWord);

        sc.close();
	}
}
