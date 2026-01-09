package com.nt.Pattern02;

public class A15PrintZigZag {

	
	public static void main(String[] args) {
		
		
		        int n = 5; // Number of rows in the pyramid

		        for (int i = 1; i <= n; i++) {
		            // Print leading spaces for alignment
		            for (int j = i; j < n; j++) {
		                System.out.print(" ");
		            }

		            // Print stars and spaces for the hollow pyramid
		            for (int k = 1; k <= (2 * i - 1); k++) {
		                if (k == 1 || k == (2 * i - 1) ) {
		                    System.out.print("*"); // Print stars at the boundary
		                } else {
		                    System.out.print(" "); // Print spaces inside
		                }
		            }

		            // Move to the next row
		            System.out.println();
		        }
		    }
		}

