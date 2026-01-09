package com.nt.pattern;

public class Pattern16 {

	public static void main(String[] args) {
		int n = 5;  // The number of rows in the pattern.

		for (int i = 1; i <= n; i++) {  // Loop through each row (from 1 to n)
		    int num = 2 * i - 1;  // Calculate the number to be printed in each row (odd numbers: 1, 3, 5, 7, 9...)
		    for (int j = 0; j < i; j++) {  // Loop through each column in the current row (i columns for row i)
		        if (j > 0) {  // If it's not the first column, print an asterisk
		            System.out.print("*");
		        }
		        System.out.print(num);  // Print the calculated number
		    }
		    System.out.println();  // Move to the next line after finishing the current row
		}
	}
}
//1
//3*3
//5*5*5
//7*7*7*7
//9*9*9*9*9
