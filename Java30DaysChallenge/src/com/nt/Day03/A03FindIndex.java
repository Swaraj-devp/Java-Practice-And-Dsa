package com.nt.Day03;

public class A03FindIndex {

	public static void main(String[] args) {

		int[] arr = { 12, 23, 48, 2, 9, 65,17 };

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == 2 ) {

				System.out.println(i+" ==>"+arr[i]);
			}else if (arr[i]==65) {
				System.out.println(i+" ==>"+arr[i]);
			}

		}

	}

}
