package com.Task.java.langPackage;

public class WrapperValueOFmethod {

	
	public static void main(String[] args) {
		
		Integer i1 = Integer.valueOf(10);
		
		System.out.println(i1);
		
		Float f = Float.valueOf(11.5f);
		
		System.out.println(f);
		
		Character ch =Character.valueOf('a');
		
		System.out.println(ch);
		
       
		Boolean b1 = Boolean.valueOf(false);
		System.out.println(b1);
		
		
		Integer i = new Integer(10);
		
		String s1 =i.toString();
		System.out.println(s1);
		
		int a =i.intValue();
		
		System.out.println(a);
		
		float f1 =i.floatValue();
		System.out.println(f1);
		
		
		long l =i.longValue();
		System.out.println(l);
		
		short s = i.shortValue();
		System.out.println(s);
		
		byte b =i.byteValue();
		System.out.println(b);
		
		double d =i.doubleValue();
		System.out.println(d);
		
	}
}
