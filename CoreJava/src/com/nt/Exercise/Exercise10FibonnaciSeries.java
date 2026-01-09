package com.nt.Exercise;

import java.util.Scanner;

public class Exercise10FibonnaciSeries {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Taking input for the number of terms
        System.out.print("Enter the number of terms in the Fibonacci series: ");
        int n = scanner.nextInt();
        
        // Initialize the first two terms
        int firstTerm = 0, secondTerm = 1;
        
        System.out.print("Fibonacci Series: ");
        
        // Print the Fibonacci series
        for (int i = 1; i <= n; i++) {
            System.out.print(firstTerm + " ");
            
            // Calculate the next term
            int nextTerm = firstTerm + secondTerm;
            // Update the terms for the next iteration
            firstTerm = secondTerm;
            secondTerm = nextTerm;
        }
        
        scanner.close();
    }
}
