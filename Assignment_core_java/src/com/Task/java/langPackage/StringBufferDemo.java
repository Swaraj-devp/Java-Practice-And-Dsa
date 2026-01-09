package com.Task.java.langPackage;

public class StringBufferDemo {

	
	public static void main(String[] args) {
		
		StringBuffer sb =new StringBuffer("sam");
		
		
		System.out.println(sb.hashCode());
		
		
		sb.append("ram");
		
		
		System.out.println(sb.hashCode());
		
		System.out.println(sb);
	
	}
}
