package com.nt.Practice;

import java.util.Scanner;

public class A16CheckUniqueCharacter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String here:");

        String str = sc.nextLine();

        boolean unique = true; // Assume all characters are unique initially

        // Nested loop to compare every character with every other character
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    unique = false; // Duplicate found
                    break; // Exit the inner loop
                }
            }
            if (!unique) {
                break; // Exit the outer loop if duplicate is found
            }
        }

        // Output the result
        if (unique) {
            System.out.println("The string contains unique characters.");
        } else {
            System.out.println("The string contains duplicate characters.");
        }
    }
}
