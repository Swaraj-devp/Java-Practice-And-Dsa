package com.nt.Practice;

import java.util.Scanner;

public class A15LongestWord {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Sentence:");
        String sentence = sc.nextLine();

        // Split the sentence into words
        String[] words = sentence.split(" ");

        String longestWord = ""; // To store the longest word

        // Iterate through each word to find the longest one
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        // Print the result
        System.out.println("The longest word is: " + longestWord);
    }
}
