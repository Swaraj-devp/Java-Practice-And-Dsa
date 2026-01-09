package com.Task.java.langPackage;

public class StringDemo {

	public static void main(String[] args) {
		
		String s = new String("ram");
		
		
		String s1 = new String("ram");
		
		
		
		System.out.println(s.hashCode());
		
		System.out.println(s1.hashCode());
		
		
		System.out.println(s.equals(s1));
	}
}
