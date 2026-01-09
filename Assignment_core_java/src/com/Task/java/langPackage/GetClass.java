package com.Task.java.langPackage;

public class GetClass {

	
	int a =10;
	
	public static void main(String[] args) {
		
		GetClass g = new GetClass();
		
		Class c  =g.getClass(); //we cannot override getClass method bcoz that is final
		
		System.out.println(c);
		
		System.out.println(c.getSuperclass());
	}
}
