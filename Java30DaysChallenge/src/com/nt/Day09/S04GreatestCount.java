package com.nt.Day09;

public class S04GreatestCount {

    public static void main(String[] args) {

        String str = "programming";

        int[] freq = new int[256]; // For all ASCII characters
        char maxChar = '\0'; // Stores the character with the highest occurrence
        int maxCount = 0; // Stores the highest occurrence count

        // Count the frequency of each character
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        // Print occurrences and find the character with the highest count
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (freq[ch] != 0) {
                System.out.println(ch + " : " + freq[ch]);

                // Check if this character has the highest frequency
                if (freq[ch] > maxCount) {
                    maxCount = freq[ch];
                    maxChar = ch;
                }

                freq[ch] = 0; // Reset frequency after printing
            }
        }

        System.out.println("Character with highest occurrence: " + maxChar + " : " + maxCount);
    }
}
