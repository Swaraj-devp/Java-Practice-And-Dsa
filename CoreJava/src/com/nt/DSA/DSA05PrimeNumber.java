package com.nt.DSA;

import java.util.Scanner;

public class DSA05PrimeNumber {

	
	 // Method to check if a number is prime
    public static boolean isPrime(int n) {
        // Handle special cases
        if (n <= 1) {
            return false; // 0 and 1 are not prime numbers
        }
        if (n <= 3) {
            return true; // 2 and 3 are prime numbers
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false; // Eliminate multiples of 2 and 3
        }

        // Check from 5 up to the square root of n
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to check if it is prime: ");
        int n = scanner.nextInt();
        
        // Check if the number is prime
        if (isPrime(n)) {
            System.out.println(n + " is a prime number.");
        } else {
            System.out.println(n + " is not a prime number.");
        }
        
        scanner.close();
    }

}
