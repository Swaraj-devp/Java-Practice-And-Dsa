package com.nt.Practice;

import java.util.Scanner;

public class A03ReverseAllCharactersAndWords {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your Statement");
        
        String statement = sc.nextLine();
        
        String[] words = statement.split(" "); // Split the statement into words
        
        StringBuilder reversedStatement = new StringBuilder();
        
        // Loop through the words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            StringBuilder reversedWord = new StringBuilder(words[i]); // Reverse the characters of the word
            reversedStatement.append(reversedWord.reverse()).append(" "); // Append the reversed word
        }
        
        System.out.println("Original Statement: " + statement);
        System.out.println("Reversed Words and Letters: " + reversedStatement.toString().trim());
    }
}
