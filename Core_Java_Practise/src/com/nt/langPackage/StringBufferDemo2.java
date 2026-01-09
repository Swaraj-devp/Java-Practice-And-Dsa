package com.nt.langPackage;

public class StringBufferDemo2 {

	public static void main(String[] args) {

	
			StringBuffer sb1 = new StringBuffer("sam");
			StringBuffer sb2 = new StringBuffer("rAM");
			
			System.out.println(sb1.hashCode());
			System.out.println(sb2.hashCode());
			sb2.append("  "+"anuse");
			System.err.println(sb2);
			System.err.println(sb1);
}
}