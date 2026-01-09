package com.nt.method03;

public class Demo {

	//3.Create a Demo class with zero parameter non static m1 method which will display “Hello”. Output should be “Hello”.
   
	public void m1() {
		
		System.out.println("Hello");
	}

	public static void main(String[] args) {
		Demo d = new Demo();
		
		d.m1();
	}
}
