package com.nt;

public class DSA01 {

	static void constantTime() {

		int array[] = { 1, 2, 3, 45, 667, 890, 898 };
		
		for (int i = 0; i < array.length; i++) {
			
			System.out.print(array[i] +" ");
		}
	}

	static void linearTime() {

		int array[] = { 1, 2, 3, 45, 667, 890, 898 };

		System.out.println(array[0]);
	}

	public static void main(String[] args) {

		linearTime();

		constantTime();
	}
}
