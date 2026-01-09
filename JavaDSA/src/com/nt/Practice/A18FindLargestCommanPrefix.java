package com.nt.Practice;

public class A18FindLargestCommanPrefix {

    public static void main(String[] args) {
        String[] input = {"flower", "flow", "flight"};
        String result = findLongestCommonPrefix(input);
        System.out.println("Longest Common Prefix: " + result);
    }

    public static String findLongestCommonPrefix(String[] strs) {
        // If the array is empty, return an empty string
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Start with the first string as the prefix
        String prefix = strs[0];

        // Compare the prefix with each string in the array
        for (int i = 1; i < strs.length; i++) {
            // Shorten the prefix until it matches the current string
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return ""; // No common prefix
                }
            }
        }

        return prefix; // Return the longest common prefix
    }
}
