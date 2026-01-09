package com.nt.Pattern02;

public class A19Butterfly {
    public static void main(String[] args) {
        int n = 5;  // Half-width of the diamond pattern

        // Upper part of the pattern
        for (int i = 1; i <= n; i++) {
            // Inner loop for leading stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Inner loop for spaces in the middle
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Inner loop for trailing stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower part of the pattern
        for (int i = n - 1; i >= 1; i--) {
            // Inner loop for leading stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Inner loop for spaces in the middle
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Inner loop for trailing stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
