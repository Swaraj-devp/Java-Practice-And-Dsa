package com.nt.fundamentals;

public class Demo29 {

	public static float m1(int i) {
		System.out.println("m1 called");
		
		return i*i;
	}
	public static void main(String[] args) {
		
		int total =(int)(100+m1(10));
		
		System.out.println(total);
	}
}
