package com.nt.fundamentals;

public class Demo12 {

	/*
	 * 12. In below example, try to print total variable in different ways which
	 * explains different ways to call static variable
	 */
	
	private static  int total =10;
	public static void main(String[] args) {
		
		Demo12 d = new Demo12();
		
		System.out.println(total);
		System.out.println(Demo12.total);
		System.out.println(d.total);
	}
}
