package com.nt.String;

public class String00ReverseEntireStringchar {
    public static void main(String[] args) {
        String statement = "Hello World from Java";
        
        // Split the statement into words
        String[] words = statement.split(" ");
        String reversedWords = "";

        // Iterate over the words array in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            reversedWords += words[i] + " "; // Add each word, followed by a space
        }

        System.out.println("Original Statement: " + statement);
        System.out.println("Reversed Words: " + reversedWords.trim());
    }
}
