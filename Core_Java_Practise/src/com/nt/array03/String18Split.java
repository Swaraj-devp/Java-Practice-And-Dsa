package com.nt.array03;

public class String18Split {

	//Split a Sentence into an Array of Words
	
	
	public static void main(String[] args) {
		
		 String sentence = "Java is fun to learn";
	        String[] words = sentence.split(" ");

	        System.out.println("Words in the sentence:");
	        for (String word : words) {
	            System.out.println(word);
	        }
	}
}
