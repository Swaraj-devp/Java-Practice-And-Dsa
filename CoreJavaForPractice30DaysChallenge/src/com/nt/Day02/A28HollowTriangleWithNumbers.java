package com.nt.Day02;

public class A28HollowTriangleWithNumbers {
    public static void main(String[] args) {
        int n = 10; // Number of rows
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Print numbers with spaces in between
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) {
                    System.out.print(j + " ");
                } else if(i == n) {
                	
                	System.out.print(j+"  ");
                }
                else {
                    System.out.print("   "); // Print spaces for internal positions
                }
            }
            System.out.println(); // Move to the next line
        }
    }
}
