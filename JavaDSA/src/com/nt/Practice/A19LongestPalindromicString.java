package com.nt.Practice;

import java.util.Scanner;

public class A19LongestPalindromicString {

    // Method to check if a word is a palindrome
    public static boolean isPalindrome(String word) {
        int start = 0;
        int end = word.length() - 1;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false; // Not a palindrome
            }
            start++;
            end--;
        }
        return true; // It's a palindrome
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine(); // Read the input sentence

        String[] words = str.split(" "); // Split the sentence into words

        String longestPalindrome = "";
        int maxLength = 0;

        for (int i = 0; i < words.length; i++) {
            // Check if the current word is a palindrome
            if (isPalindrome(words[i]) && words[i].length() > maxLength) {
                longestPalindrome = words[i]; // Update the longest palindrome
                maxLength = words[i].length();
            }
        }

        // Output the result
        if (!longestPalindrome.isEmpty()) {
            System.out.println("Longest Palindromic Word: " + longestPalindrome);
        } else {
            System.out.println("No palindromic word found.");
        }

        sc.close();
    }
}
