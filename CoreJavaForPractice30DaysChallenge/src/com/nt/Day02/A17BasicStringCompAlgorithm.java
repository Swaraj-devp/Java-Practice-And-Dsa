package com.nt.Day02;

public class A17BasicStringCompAlgorithm {

    public static void main(String[] args) {
        String input = "aaabbbbbcfffffdddddeeee";
        String compressed = compressString(input);
        System.out.println("Compressed String: " + compressed);
    }

    private static String compressString(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                compressed.append(str.charAt(i)).append(count);
                count = 1;
            }
        }

        // Append the last character and its count
        compressed.append(str.charAt(str.length() - 1)).append(count);

        // Always return the compressed string (removed length check)
        return compressed.toString();
    }
}
