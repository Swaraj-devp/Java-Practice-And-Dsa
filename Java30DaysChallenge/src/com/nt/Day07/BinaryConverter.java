package com.nt.Day07;

import java.util.Scanner;

public class BinaryConverter {
    public static int binaryConverter(String str) {
        int decimal = 0;
        int power = 0;
        
        // Iterate from the last character (rightmost bit) to the first (leftmost bit)
        for (int i = str.length() - 1; i >= 0; i--) {
            char bit = str.charAt(i); // Get each bit
            if (bit == '1') {
                decimal += (1 << power); // Equivalent to 2^power
            }
            power++; // Increase power for the next bit
        }
        
        return decimal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a binary number:");
        String binaryString = sc.nextLine();
        sc.close(); // Close the scanner to prevent resource leak
        
        System.out.println("Decimal value: " + binaryConverter(binaryString));
    }
}
