package com.nt.method06;

public class Demo {
   
	/*
	 * 6.Create a Demo class with m2 method which will accept one integer value and
	 * one float value. Perform its addition and display in m2 itself.
	 */
    
	public void m2(int a ,float b) {
		
		System.out.println(a+b);
		
		
	}
	public static void main(String[] args) {
		Demo  d  =new Demo();
		
		d.m2(10, 12);
		
	}

}
