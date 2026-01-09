package com.nt.ArraysTwoDimensional;

import java.util.Scanner;

public class Array02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Rows Here");
		int rows = sc.nextInt();
		System.out.println("Enter Columns Here");
		int column = sc.nextInt();

		int[][] numbers = new int[3][5];

		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < column; j++) {

				numbers[i][j] = sc.nextInt();
			}
		}
		System.out.println("Enter X here");
		int x =sc.nextInt();
		

		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < column; j++) {

				if (numbers[i][j]==x) {
					
					System.out.println("X Found At Location ("+i+", "+j +")");
				}
			}
		
		}

	}
}
