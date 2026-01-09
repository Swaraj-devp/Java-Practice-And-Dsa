package com.Task28;

public class Demo {

	public static int m1(int i) {
		System.out.println("m1 called");
		return i*i;
	}
	public static void main(String[] args) {

		Demo.m1(5);
		
		int total = 100 +m1(5);
		System.out.println(total);
		
	}

}
