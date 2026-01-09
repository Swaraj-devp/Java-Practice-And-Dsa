package com.nt.Day09;

public class S10FindDuplicatesInString {
    public static void main(String[] args) {
        String str = "programming";
        int[] count = new int[256];

        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i)]++;
        }

        System.out.println("Duplicate characters in \"" + str + "\":");
        boolean hasDuplicates = false;

        for (int i = 0; i < 256; i++) {
            if (count[i] > 1) {
                System.out.println("'" + (char)i + "' appears " + count[i] + " times");
                hasDuplicates = true;
            }
        }

        if (!hasDuplicates) {
            System.out.println("No duplicate characters found");
        }
    }
}