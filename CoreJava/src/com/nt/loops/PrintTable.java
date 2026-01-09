package com.nt.loops;

import java.util.Scanner;

public class PrintTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number here");
		int n = sc.nextInt();
		for (int i = 1; i < 11; i++) {
			System.out.println(i*n);
		}
	}
}
