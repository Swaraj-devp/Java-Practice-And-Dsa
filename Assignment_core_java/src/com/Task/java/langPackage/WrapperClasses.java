package com.Task.java.langPackage;

public class WrapperClasses {

	public static void main(String[] args)  {
		
		Integer i1 =new  Integer(10);//10
		
		System.out.println(i1);
		
		
		Integer i2 = new Integer("10"); //10		
		System.out.println(i2);
		
		
		Integer i3 = new Integer("20");//number Format Exception
		
		
		System.out.println(i3);
		
		
		Float f = new Float(10.5f);
		
		System.out.println(f);
		
		
		Float f1 = new Float("10.5f");
		
		System.err.println(f1);
		
		
		Float f2 = new Float("10.5");
		
		System.out.println(f2);
		
		
		Float f3 = new Float(10.5);
		
		System.out.println(f3);
		
		
		Boolean b = new Boolean(true);
		System.out.println(b);
		
		Boolean b1 = new Boolean(false);
		System.out.println(b1);
		
		Boolean b2 = new Boolean("true");
		System.out.println(b2);
	
		Boolean b3 = new Boolean("yes");
		
		System.out.println(b3);
		
		
		WrapperClasses w = new WrapperClasses();
		
		w.m1(1000);
		
		
		
	}
	
	public float m1(float f) {
		
		System.out.println(f);
		return f;
		

	}
	
}
