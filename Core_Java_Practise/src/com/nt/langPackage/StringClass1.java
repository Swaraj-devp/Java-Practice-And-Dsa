package com.nt.langPackage;

public class StringClass1 {

	public static void main(String[] args) {
		
		//there are two ways to create String class object
		String s  = "sam";
		
		String s1 = new String("ram");
		
		
		System.out.println(s);
		System.out.println("=");
		System.out.println(s1);
		System.err.println(s.equals(s1));
	}
}
