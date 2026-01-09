package com.nt.langPackage;

public class StringBufferDemo {

	public static void main(String[] args) {
		
		StringBuffer  sb = new StringBuffer("sam");
		System.out.println(sb.hashCode());
		
		sb.append("ram");
		
		System.out.println(sb.hashCode());
		
		System.err.println(sb);
	}
}
//This class object is mutable that is we can modify string buffer object.