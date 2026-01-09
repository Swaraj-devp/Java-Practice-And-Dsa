package com.nt.langPackage;

public class GetClass1 {

	int a =10;
	public static void main(String[] args) {
		GetClass1 gc = new GetClass1();
		Class c =gc.getClass();
		System.out.println(c.getSuperclass());
		
		String s  = "sam";
		Class c1 =s.getClass();
		System.err.println(c1.getSimpleName());
		System.err.println(c1.getSuperclass().getSimpleName());
	}
}
