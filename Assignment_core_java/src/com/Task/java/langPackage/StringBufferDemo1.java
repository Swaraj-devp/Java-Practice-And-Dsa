package com.Task.java.langPackage;

public class StringBufferDemo1 {

	public static void main(String[] args) {
		
		StringBuffer sb1 = new StringBuffer("sam");
		
		System.out.println(sb1.hashCode());
		System.out.println(sb1);
		
		
       sb1 = new StringBuffer("ram");
		
		System.out.println(sb1.hashCode());
		System.out.println(sb1);
	}
}
