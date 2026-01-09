package com.nt.Day08;

import java.util.Arrays;

public class S04Anagram {

    public static void main(String[] args) {

        String str1 = "listen";
        String str2 = "silent";

        // If lengths are not the same, they cannot be anagrams
        if (str1.length() != str2.length()) {
            System.out.println("Not anagrams");
            return;
        }

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sort both character arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Correct way to compare arrays
        boolean isAnagram = Arrays.equals(arr1, arr2);

        if (isAnagram) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not anagrams");
        }
    }
}
