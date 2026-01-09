package com.nt.Practice;

public class A14OneStringIsRotationAnother {

    public static void main(String[] args) {
        String str = "swaraj";
        String str2 = "awsjar";

        // Check if both strings have the same length
        if (str.length() != str2.length()) {
            System.out.println("Strings are not rotations of each other.");
            return;
        }

        // Concatenate the original string with itself
        String concatenated = str + str;   //swarajswaraj

        // Check if the second string is a substring of the concatenated string
        if (concatenated.contains(str2)) {
            System.out.println("One string is a rotation of another.");
        } else {
            System.out.println("Strings are not rotations of each other.");
        }
    }
}
