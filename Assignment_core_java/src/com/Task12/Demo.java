package com.Task12;

public class Demo {

	private static int total=10;
	public static void main(String[] args) {
		System.out.println(total);
		
		System.out.println(Demo.total);
		
		
		Demo d = new Demo();
		
		System.out.println(d.total);
		
		Demo d1 =null;
		
		System.out.println(d1.total);

	}

}
