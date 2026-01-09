package com.nt.Day01;

public class SD01ReverseEntireStatement {

	
	public static void main(String[] args) {
		
		String str  = "hello ,How Are You Swaraj";
		
		String [] words =str.split(" ");
		String reversedWords = "";

        // Iterate over the words array in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            reversedWords += words[i] + " "; // Add each word, followed by a space
        }

        System.out.println("Original Statement: " + str);
        System.out.println("Reversed Words: " + reversedWords.trim());
    }
}
