package com.nt.array03;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class String20Shuffle {

	//Shuffle the Elements of a String Array Randomly
	
	
	public static void main(String[] args) {
        String[] words = {"apple", "banana", "kiwi", "grape"};
        List<String> wordList = Arrays.asList(words);
        Collections.shuffle(wordList);

        System.out.println("Shuffled array:");
        for (String word : wordList) {
            System.out.print(word + " ");
        }
    }
}
