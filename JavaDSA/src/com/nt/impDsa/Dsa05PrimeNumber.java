package com.nt.impDsa;

import java.util.Scanner;

public class Dsa05PrimeNumber {

    // Prime Number Check
    // Write a Java program to check if a given number is prime.

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number here: ");

        int num = sc.nextInt();

        boolean isPrime = true; // Initialize as true

        if (num <= 1) {
            isPrime = false; // Numbers less than or equal to 1 are not prime
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) { // Use i <= Math.sqrt(num)
                if (num % i == 0) {
                    isPrime = false; // Number is divisible, so it's not prime
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }

        sc.close(); // Close the scanner to release resources
    }
}
