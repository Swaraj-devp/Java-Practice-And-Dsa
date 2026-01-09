package com.nt.fundamentals;

public class Demo28 {

	public static int  m1(int i) {
		
		System.err.println("m1 called");
		
		return i*i;
	}
	
	public static void main(String[] args) {
		
		
		int total=100+m1(14);
		
		System.out.println(total);
	}
	
}
