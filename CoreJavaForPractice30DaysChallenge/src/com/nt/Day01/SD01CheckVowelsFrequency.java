package com.nt.Day01;

public class SD01CheckVowelsFrequency {

    public static void main(String[] args) {

        String str = "aaaaeeeeiiiiooouuuusdaknnbmvcakdjs";

        // Convert the string to lowercase
        str = str.toLowerCase();

        // Variables to store frequency of vowels
        int countA = 0;
        int countE = 0;
        int countI = 0;
        int countO = 0;
        int countU = 0;

        // Loop through each character of the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            switch (ch) {
                case 'a': 
                    countA++;
                    break;
                case 'e': 
                    countE++;
                    break;
                case 'i': 
                    countI++;
                    break;
                case 'o': 
                    countO++;
                    break;
                case 'u': 
                    countU++;
                    break;
                default:
                    // Ignore non-vowel characters
                    break;
            }
        }

        // Print the frequency of each vowel
        System.out.println("Frequency of 'a': " + countA);
        System.out.println("Frequency of 'e': " + countE);
        System.out.println("Frequency of 'i': " + countI);
        System.out.println("Frequency of 'o': " + countO);
        System.out.println("Frequency of 'u': " + countU);
    }
}
