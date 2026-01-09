package com.nt.Practice;

public class A17StringCompression {

    public static void main(String[] args) {
        String input = "aaabbc";
        String compressed = compressString(input);
        System.out.println("Compressed String: " + compressed);
    }

    public static String compressString(String str) {
        if (str == null || str.isEmpty()) {
            return str; // Return the string as is if it's null or empty
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 0; i < str.length(); i++) {
            // Check if the current character is the same as the next one
            if (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                // Append the character and its count to the compressed string
                compressed.append(str.charAt(i));
                compressed.append(count);
                count = 1; // Reset the count
            }
        }

        // If the compressed string is shorter, return it; otherwise, return the original string
        if (compressed.length() < str.length()) {
            return compressed.toString();
        } else {
            return str; // Return the original string if the compressed one is longer
        }
    }
}
