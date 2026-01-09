package com.nt.InterviewAsked;

public class A04PalindromeBtn1to100 {
    public static void main(String[] args) {
        // Print all palindrome numbers from 1 to 100
        System.out.println("Palindrome numbers from 1 to 100:");
        for (int i = 1; i <= 100; i++) {
            if (isPalindrome(i)) {
                System.out.println(i);
            }
        }
    }

    // Method to check if a number is palindrome
    public static boolean isPalindrome(int number) {
        int original = number;  // Store the original number
        int reversed = 0;       // Variable to store the reversed number
        
        // Reverse the digits of the number
        while (number != 0) {
            int digit = number % 10;    // Get the last digit
            reversed = reversed * 10 + digit;  // Add it to the reversed number
            number /= 10;  // Remove the last digit
        }
        
        // Check if the original number and the reversed number are the same
        return original == reversed;
    }
}
