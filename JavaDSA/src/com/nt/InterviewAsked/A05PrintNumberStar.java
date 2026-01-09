package com.nt.InterviewAsked;

public class A05PrintNumberStar {

    public static void main(String[] args) {
        int n = 32; // You can change the value of n as needed
        printNoAndStar(n);
    }

    private static void printNoAndStar(int n) {
        int count = 1;
        int last = 10;

        // Outer loop to control rows
        while (count <= n) {
            // Inner loop to print numbers or stars
            while (count <= last && count <= n) {
                if (count <= last - 5) {
                    System.out.print(count);
                } else {
                    System.out.print("*");
                }
                count++;
            }
            System.out.println();
            last += 10;
        }
    }
}
