package com.nt.fundamentals;

public class Demo11 {
	/*
	 * 11. In below example ,try to call show method in different ways which
	 * explains different ways to call static methods
	 */
	
	public static void main(String[] args) {
		Demo11.show();
		Demo11 d = new Demo11();
		d.show();
		
	}
	
	public static void show() {
		System.out.println("hey swaraj here");

	}
}
