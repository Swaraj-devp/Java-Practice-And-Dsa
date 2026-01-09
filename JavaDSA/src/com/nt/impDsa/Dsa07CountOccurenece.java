package com.nt.impDsa;

public class Dsa07CountOccurenece {

//	 Count Occurrences of a Character
//	 Write a Java function that counts the occurrences of a specific character in a string.
//
	
	public static void main(String[] args) {
		
		String str ="programming=";
		
		char target='g';
		
		int result =countOccurence(str ,target);
		
		System.out.println("The character '" + target + "' appears " + result + " times in the string.");
		 
	}

	private static int countOccurence(String str, char ch) {
		int count =0;
		
		for (int i = 0; i < str.length(); i++) {
			
			if (str.charAt(i) == ch) {
                count++;
            }
        }

        return count;
	}
}
