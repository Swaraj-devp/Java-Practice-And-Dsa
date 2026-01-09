package com.nt.Day08;

public class S02SmallestString {

    public static void main(String[] args) {

        String sentence = "love programming in java";  

        String[] words = sentence.split(" ");  
        String smallest = words[0];  // Assume first word is the smallest initially

        for (String word : words) {
            if (word.length() < smallest.length()) { // Find smallest word
                smallest = word;
            }
        }

        System.out.println("Smallest word: " + smallest);
    }
}
