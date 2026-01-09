package com.nt.langPackage;

public class StringClass3 {

	public static void main(String[] args) {
		
		String s = new String("Sam");
		
		String s1 = new String("ram");
		
		System.out.println(s.hashCode());
		
		System.out.println(s1.hashCode());
		
		System.out.println(s.equals(s1));
	}
}
/*
 * According to java 1.6, if we use new keyword to create string class object,
 * it will create new object every time and that too in heap area. So according
 * to java 1.6, JVM will create two objects. But in java 1.8, if we use new
 * keyword also it will create string object in String constant pool area. So,
 * according to java 1.8, JVM will create only one object.
 */