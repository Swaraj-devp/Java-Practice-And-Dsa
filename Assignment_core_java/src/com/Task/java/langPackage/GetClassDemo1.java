package com.Task.java.langPackage;

public class GetClassDemo1 {


	public static void main(String[] args) {
		
	
	String s ="sam";
	
	Class c =s.getClass();
	
	System.out.println(c.getSimpleName());
	
	
	System.out.println(c.getSuperclass().getSimpleName());
	

	}		
}
