package com.nt.langPackage;

public class WrapperDemo {

	public static void main(String[] args) {
		
		Integer i = new Integer(10);
		System.out.println(i);
		
		
		Integer i1 = new Integer("10");
		System.out.println(i1);
		
		Integer i2 = new Integer("ten");
		System.out.println(i2); //number format exception
	}
}
