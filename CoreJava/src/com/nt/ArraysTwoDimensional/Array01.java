package com.nt.ArraysTwoDimensional;

import java.util.Scanner;

public class Array01 {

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

		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < column; j++) {

				System.out.print(numbers[i][j]+" ");
			}
			System.out.println();
		}

	}
}
