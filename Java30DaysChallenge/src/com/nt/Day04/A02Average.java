package com.nt.Day04;

public class A02Average {

	public static void main(String[] args) {

		int[] arr = { 22, 22, 22, 22 };

		double average;

		double sum = 0;

		for (int num : arr) {

			sum += num;
		}

		average = sum / arr.length;

		System.out.println("Average of Elementt : " + average);

	}

}
