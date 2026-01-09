package com.Task29;

public class Demo {

	public static float m1(int i) {
		System.out.println("m1 called");
		return i*i;
	}
	public static void main(String[] args) {
		m1(11);
		
		float total =100+m1(11);
		System.out.println(total);
		

		
	}

}
