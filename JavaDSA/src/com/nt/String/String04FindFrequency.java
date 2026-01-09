package com.nt.String;

import java.util.Scanner;

public class String04FindFrequency {
	public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user for input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        // Iterate over each character in the string
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            int count = 0;
            
            // Count occurrences of the current character
            if (ch != ' ') {  // Ignore spaces
                for (int j = 0; j < input.length(); j++) {
                    if (input.charAt(j) == ch) {
                        count++;
                    }
                }
                
                // Print the frequency of the character only once
                System.out.println(ch + ": " + count);
                // Replace the character with a space so it won't be counted again
                input = input.replace(String.valueOf(ch), " ");
            }
        }
        
        scanner.close();
    }
}
