package com.nt.Practice;

public class A20StringRearrangedCanBePalindrome {

    public static boolean canFormPalindrome(String str) {
        // Create an array to count frequencies of characters (assuming ASCII characters)
        int[] freq = new int[256]; // 256 for ASCII characters

        // Count the frequency of each character
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq[ch]++; // Increment the count for the character
        }

        // Count how many characters have an odd frequency
        int oddCount = 0;

        // Check the frequency array
        for (int i = 0; i < 256; i++) {
            if (freq[i] % 2 != 0) {
                oddCount++;
            }
        }

        // For a string to be rearranged into a palindrome, there can be at most one character with an odd frequency
        return oddCount <= 1;
    }

    public static void main(String[] args) {
        String str = "madam"; // Test with any input

        if (canFormPalindrome(str)) {
            System.out.println("The string can be rearranged into a palindrome.");
        } else {
            System.out.println("The string cannot be rearranged into a palindrome.");
        }
    }
}
