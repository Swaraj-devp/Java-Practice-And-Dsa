package com.nt.task14;

public class Demo {
//11.Write a program which will explain to me, static variables can be accessed in all the methods of that class.
	
	static int a =10;
	static int b =4;
	
	
	
	
	public void add() {
		
		System.out.println(a+b);
	}
	public void sub() {
		System.out.println(a-b);
		
	}
	public void multi() {
		System.out.println(a*b);
	}
	
	public static void main(String[] args) {
		Demo d = new Demo();
		d.add();
		d.sub();
		d.multi();
	}
}
