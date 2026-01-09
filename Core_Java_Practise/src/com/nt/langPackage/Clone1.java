package com.nt.langPackage;

public class Clone1 implements Cloneable {

	int a =10;
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Clone1 c = new Clone1();
		
		Clone1 c1 = (Clone1)c.clone();
		
		System.out.println(c.a);
		System.out.println(c1.a);
		System.err.println(c.hashCode());
		System.err.println(c1.hashCode());
	}
}
